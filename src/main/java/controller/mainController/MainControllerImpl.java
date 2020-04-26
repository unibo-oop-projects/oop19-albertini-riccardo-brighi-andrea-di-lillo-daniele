package controller.mainController;

import controller.ViewGameController;
import controller.ballscontroller.*;
import element.*;
import javafx.scene.shape.Shape;
import javafx.util.Pair;
import model.ball.Ball;
import model.ball.BallBuilderImpl;
import model.block.Block;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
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

    private Optional<Player> player;
    private int currentScore;
    private int maxRows;
    private int currentRow = 0;
    private boolean gameOver = false;
    private Map<Pair<Integer, Integer>, Block> blocks;
    private BallsController ballsController;
    private GameState gameState;
    private GameState oldGameState;
    private ViewGameController gameController;
    private Supplier<MainController> sup;
    private CollisionImpl collisionManager;
    private int moneyEarned = 0;
    private GameThreadImpl threa;

    public MainControllerImpl(ViewGameController gameController){
        //TODO fillare con argomenti corretti
        System.getProperties().list(System.out);

        this.collisionManager = new CollisionImpl(null, 400, 350, 0, 0);
        this.gameController = gameController;
        collisionManager.updateBlocks(this.getBlocks());

        Observer<Ball> checkCollision = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball arg) {
                CollisionImpl collManager = new CollisionImpl(getBlocks(), 540, 350, 120, 0);
                Optional<CollisionDetectedImpl> cdO = collManager.checkCollision(arg);
                if(cdO.isPresent()){
                    CollisionDetectedImpl cd = cdO.get();
                    if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                        //TODO politiche di gestione bonus
                    }
                    if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                        System.out.println("COLLISIONEEEEEEEEEEEEEEEEEEEEEE");
                        arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                        notifyHittedBlocks(cd.getBlocks().get());
                    }
                    if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                        System.out.println("COLLISIONE CON BORDO");
                        arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                    }
                    if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isEmpty()){
                        System.out.println("ERRORE----------------------------------------------------------");
                        arg.collision(cd.getNewCenterPosition().get(), Elements.VECTOR_NULL);
                    }
                }
            }
        };

        Observer<Set<? extends Ball>> endLaunchControl = new Observer<Set<? extends Ball>>() {
            @Override
            public void update(Source<? extends Set<? extends Ball>> source, Set<? extends Ball> argument) {
                try{
                    allBallsBackToHome();
                } catch(IOException e){

                }
            }
        };

        Observer<Ball> stopObserver = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball argument) {

            }
        };
        //type time e pause non possono essere null
        ballsController = new BallsControllerBuilderImpl().addType(BallsControllerBuilder.Type.MULTI_THREAD)
                                                        .addBallsBuilder(new BallBuilderImpl().addDamage(1)
                                                                .setRadius(8)
                                                                .addMovementObserver(checkCollision)
                                                                .addStartSpeed(100)
                                                                .addStopObserver(stopObserver)
                                                        )
                                                        .addEndLaunchObserver(endLaunchControl)
                                                        .addPause(BallsControllerBuilder.Pause.PAUSE)
                                                        .addInitialBalls(3)
                                                        .addMinusAngleDegrees(-160.0)
                                                        .addNumberOfStepBetweenBalls(1)
                                                        .addTime(TimeType.EFFECTIVE_TIME)
                                                        .addTimeMeasures(TimeConverterUnit.SECOND)
                                                        .addStartPosition(new Point2DImpl(150,530))
                                                        .addTimeInterval(20)
                                                        .build();
        this.threa = new GameThreadImpl() {
            @Override
            public void run() {
                while(true){
                    //TODO provare con wait e notifyAll
                    if(!this.isPause()){
                        try {
                            sleep(20);
                            List<Shape> l = getBlocks();
                            System.out.println("Attivo");
                            getBallsPosition();

                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        System.out.println("In pausa");
                        this.waitEndPause();
                    }
                }
            }
        };

    }

    @Override
    public BallColor getColor(){
        return BallColor.BLUE;
    }

    @Override
    public int getRadius(){
        return 3;
    }

    @Override
    public Optional<Point2D> getBallsStartPosition(){
        return Optional.of(new Point2DImpl(150,530));
    }

    @Override
    public Optional<Point2D> getStartPosition(){
        return Optional.of(new Point2DImpl(this.ballsController.getBalls().stream().findAny().get().getPosition().getX(),410));
    }

    @Override
    public int getPlayerBestScore() throws IOException {
        return PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().getBestScore();
    }

    public void setGameOver(){
        this.threa.endLaunch();
    }

    public void Launch(){
        this.gameState = GameState.WAIT_END_LAUNCH;
        System.out.println("LANCIATO");
        if(this.threa.isStarted() == 1){
            System.out.println("RESTARTTT");
            this.threa.resumeGame();
        } else {
            this.threa.start();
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
        boolean response;
        int damage = this.ballsController.getBalls().stream().findAny().get().getDamage();
        for (Shape p : blocks) {
            this.gameController.normalBlockHit(p, damage);
        }
    }

    @Override
    public boolean isGameFinished() {
        return this.gameOver;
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
    public void addMoney(int money) throws IOException {
        this.moneyEarned ++;
    }

    public void getBallsPosition(){
        this.ballsController.getBalls().stream().peek(i -> System.out.println(i.getPosition()));
        this.gameController.drawBalls(this.ballsController.getBalls().stream().map(i -> i.getPosition()).collect(Collectors.toSet()));
    }

    @Override
    public void addBall() {
        this.ballsController.addBall();
    }

    @Override
    public void setPositionLaunch(Vector2D vector) {
        //TODO controllare vettore
        Vector2D vectorTest = new Vector2DImpl(vector.getXComponent()*(-1), vector.getYComponent()*(-1));
        System.out.println((vector.toString()));
        System.out.println((vector.getNormalizedVector().toString()));
        ballsController.launchBalls(vector.getNormalizedVector());
        this.Launch();
    }

    @Override
    public List<Block> getColumnOfBlocks(int colIndex) {
        return this.blocks.entrySet().stream().filter((x) -> x.getKey().getValue()  == colIndex).map(Map.Entry::getValue).collect(Collectors.toList());
    }

    @Override
    public List<Block> getRowOfBlocks(int rowIndex) {
        return this.blocks.entrySet().stream().filter((x) -> x.getKey().getKey()  == rowIndex).map(Map.Entry::getValue).collect(Collectors.toList());
    }

    @Override
    public Set<Ball> getBalls() {
        return this.ballsController.getBalls();
    }

    @Override
    public List<Shape> getBlocks() {
        var blocks = this.gameController.getMyBlock();
        this.collisionManager.updateBlocks(blocks);

        return blocks;
    }

    @Override
    public void allBallsBackToHome() throws IOException {
        //TODO dire a modder di aggiungere una nuova riga
        if(this.currentRow < 7){
            this.incrementScore();
            this.gameState = GameState.READY_TO_LAUNCH;
        } else {
        }
        this.threa.pauseGame();

        gameController.newLine();
    }

    @Override
    public void gameOver(){
        this.gameOver = true;
    }

    @Override
    public void pauseGame() {
        this.gameState = GameState.PAUSED;
        this.oldGameState = this.gameState;
        this.threa.pauseGame();
        this.ballsController.pause();
    }

    @Override
    public void restartGame() {
        this.gameState = GameState.READY_TO_LAUNCH;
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
