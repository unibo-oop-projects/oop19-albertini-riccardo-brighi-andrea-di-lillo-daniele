package controller.mainController;

import controller.ballscontroller.*;
import controller.ballscontroller.Time.TimeConverterUnit;
import controller.ballscontroller.Time.TimeType;
import controller.viewgameController.ViewGameController;
import element.*;
import javafx.scene.shape.Shape;
import javafx.util.Pair;
import model.ball.Ball;
import model.ball.BallBuilderImpl;
import model.block.Block;
import model.collision.CollisionManager;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionManagerImpl;
import model.player.Player;
import model.player.PlayersCollectionImpl;
import utility.BallColor;
import utility.GameThreadImpl;
import utility.Observer;
import utility.Source;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class MainControllerImpl implements MainController {

    enum GameState{
        PAUSED,
        WAIT_END_LAUNCH,
        READY_TO_LAUNCH
    }

    private static final int TOP = 540;
    private static final int BOTTOM = 110;
    private static final int RIGHT = 0;
    private static final int LEFT = 350;
    private static final int START_X = 150;
    private static final int START_Y = 410;
    private static final double MINUS_ANGLE_DEGREE = -175.0;

    private Player player;
    private int currentScore;
    private int currentRow = 0;
    private boolean gameOver = false;
    private Map<Pair<Integer, Integer>, Block> blocks;
    private BallsController ballsController;
    private GameState gameState;
    private GameState oldGameState;
    private ViewGameController gameController;
    private Supplier<MainController> sup;
    private int moneyEarned = 0;
    private GameThreadImpl threa;
    private CollisionManager collManager;

    public MainControllerImpl(ViewGameController gameController) throws IOException {
        //TODO fillare con argomenti corretti
        System.getProperties().list(System.out);
        this.player = PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get();
        this.gameController = gameController;
        collManager = new CollisionManagerImpl(getBlocks(), TOP, LEFT, BOTTOM, RIGHT);



        Observer<Ball> checkCollision = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball arg) {
                if(!arg.isAbleToCollide()) {
                    return;
                }
                collManager.updateBlocks(getBlocks());
                Optional<CollisionDetectedImpl> cdO = collManager.checkCollision(arg);
                if(cdO.isPresent()){
                    CollisionDetectedImpl cd = cdO.get();
                    if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                        //TODO politiche di gestione bonus
                        gameController.blockHit(cd.getBlocks().get(), 0);
                        arg.notAbleToCollide();
                    }
                    if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                        arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                        notifyHittedBlocks(cd.getBlocks().get());
                    }
                    if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                        arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                    }
                    if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isEmpty()){
                        arg.collision(cd.getNewCenterPosition().get(), Elements.VECTOR_NULL);
                    }
                } else {
                    arg.ableToCollide();
                }
            }
        };

        Observer<Set<? extends Ball>> endLaunchControl = new Observer<Set<? extends Ball>>() {
            @Override
            public void update(Source<? extends Set<? extends Ball>> source, Set<? extends Ball> argument) {
                try{
                    allBallsBackToHome();
                } catch(IOException e){
                    e.printStackTrace();
                }
            }
        };

        //type time e pause non possono essere null
        ballsController = new BallsControllerBuilderImpl().addType(BallsControllerBuilder.Type.MULTI_THREAD)
                                                        .addBallsBuilder(new BallBuilderImpl()
                                                                .addDamage(1)
                                                                .setRadius(getRadius())
                                                                .addMovementObserver(checkCollision)
                                                                .addStartSpeed(150)
                                                        )
                                                        .addEndLaunchObserver(endLaunchControl)
                                                        .addPause(BallsControllerBuilder.Pause.PAUSE)
                                                        .addInitialBalls(5)
                                                        .addMinusAngleDegrees(MINUS_ANGLE_DEGREE)
                                                        .addNumberOfStepBetweenBalls(1)
                                                        .addTime(TimeType.EFFECTIVE_TIME)
                                                        .addTimeMeasures(TimeConverterUnit.SECOND)
                                                        .addStartPosition(new Point2DImpl(START_X,TOP-getRadius()))
                                                        .addTimeInterval(20)
                                                        .build();
        this.threa = new GameThreadImpl() {
            @Override
            public void run() {
                while(true){
                    //TODO provare con wait e notifyAll
                    if(this.isEndGame())
                        break;
                    if(!this.isPause()){
                        try {
                            sleep(20);
                            List<Shape> l = getBlocks();
                            //System.out.println("Attivo");
                            newGameCycle();

                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        System.out.println("In pausa");
                        this.waitEndPause();
                    }
                }
                System.out.println("Terminato");
            }
        };

        this.gameState = GameState.READY_TO_LAUNCH;
    }

    @Override
    public double getMinusAngleDegrees() {
        return MINUS_ANGLE_DEGREE;
    }

    @Override
    public BallColor getColor(){
        return this.player.getCurrentColor();
    }
    //TODO modificare radius
    @Override
    public int getRadius() {
        return this.player.getCurrentBallRadius();
    }

    @Override
    public Optional<Point2D> getBallsStartPosition() {
        return Optional.of(new Point2DImpl(START_X,TOP-getRadius()));
    }

    @Override
    public Optional<Point2D> getStartPosition(){
        if (this.isLaunchPossible()) {
            return Optional.of(new Point2DImpl(this.ballsController.getBalls().stream().findAny().get().getPosition().getX(),START_Y+getRadius()));
        } else {
            return Optional.empty();
        }
    }

    @Override
    public int getEarnedMoney() {
        return this.moneyEarned;
    }

    @Override
    public int getPlayerBestScore() throws IOException {
        return PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().getBestScore();
    }

    public void Launch(){
        if(this.isLaunchPossible()){
            System.out.println("LANCIATO");
            if(this.threa.isStarted() == 1){
                System.out.println("RESTARTTT");
                this.threa.resumeGame();
            } else {
                this.threa.start();
            }
            this.gameState = GameState.WAIT_END_LAUNCH;
        }
    }

    @Override
    public boolean isLaunchPossible() {
        if(this.gameState != GameState.READY_TO_LAUNCH)
            return false;
        return true;
    }

    @Override
    public void notifyHittedBlocks(List<Shape> blocks) {
        int damage = this.ballsController.getBalls().stream().findAny().get().getDamage();
        for (Shape p : blocks) {
            this.gameController.blockHit(blocks, damage);
        }
    }

    @Override
    public int getScore() {
        return this.currentScore;
    }

    @Override
    public void incrementScore() {
        this.currentScore++;
    }

    @Override
    public void incrementMoney() {
        this.moneyEarned ++;
    }

    private void newGameCycle(){
        this.ballsController.getBalls().forEach((i -> {
            System.out.println("Oggetto: "+i+"Posizione: "+i.getPosition()+" - Vettore: "+i.getDirection());
        }));
        this.gameController.drawBalls(this.ballsController.getBalls().stream().map(i -> i.getPosition()).collect(Collectors.toSet()));
    }

    @Override
    public void addBall() {
        this.ballsController.addBall();
    }

    @Override
    public void setPositionLaunch(Vector2D vector) {
        if(ballsController.isValidLaunch(vector)){
            ballsController.launchBalls(vector.getNormalizedVector());
            this.Launch();
        } else {
            System.out.println("Vettore non corretto");
        }
    }

    @Override
    public Set<Ball> getBalls() {
        return this.ballsController.getBalls();
    }

    @Override
    public List<Shape> getBlocks() {
        var blocks = this.gameController.getMyBlock();
        return blocks;
    }

    @Override
    public void allBallsBackToHome() throws IOException {
        this.newGameCycle();
        this.incrementScore();
        this.threa.pauseGame();
        this.gameState = GameState.READY_TO_LAUNCH;
        gameController.newLine();
    }

    @Override
    public void gameOver(){
        this.threa.endThread();
        this.gameOver = true;
    }

    @Override
    public void pauseGame() {
        this.oldGameState = this.gameState;
        this.gameState = GameState.PAUSED;
        this.threa.pauseGame();
        this.ballsController.pause();
    }

    @Override
    public void restartGame() {
        this.gameState = this.oldGameState;
        this.threa.resumeGame();
        this.ballsController.restart();
    }

    @Override
    public boolean isPaused() {
        if(this.gameState == GameState.PAUSED)
            return true;
        else
            return false;
    }
}
