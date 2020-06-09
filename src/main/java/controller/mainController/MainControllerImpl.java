package controller.mainController;

import controller.ballscontroller.*;
import controller.ballscontroller.time.TimeConverterUnit;
import controller.ballscontroller.time.TimeType;
import controller.viewgameController.ViewGameController;
import element.*;
import javafx.scene.shape.Shape;
import model.ball.Ball;
import model.ball.BallBuilderImpl;
import model.collision.CollisionManager;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionManagerImpl;
import model.player.Player;
import model.player.PlayersCollectionImpl;
import org.json.simple.parser.ParseException;
import org.tinylog.Logger;
import utility.BallColor;
import utility.GameThreadImpl;
import utility.Observer;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class MainControllerImpl implements MainController {

    enum GameState{
        PAUSED,
        WAIT_END_LAUNCH,
        READY_TO_LAUNCH
    }

    private static final int TOP = 538;
    private static final int BOTTOM = 110;
    private static final int RIGHT = 0;
    private static final int LEFT = 350;
    private static final int START_X = 150;
    private static final int START_Y = 410;
    private static final double MINUS_ANGLE_DEGREE = -170.0;
    private static final int STANDARD_DAMAGE = 1;
    private static final int START_SPEED = 150;
    private static final int LIMIT_SPEED = 180;
    private static final int INCREMENT_STEP = 50;
    private static final int INITIAL_BALLS = 1;
    private static final int STEP_BETWEEN_BALLS = 1;
    private static final int TIME_INTERVAL = 20;

    private Player player;
    private BallsController ballsController;
    private GameState gameState;
    private GameState oldGameState;
    private ViewGameController viewController;
    private GameThreadImpl gameThread;
    private CollisionManager collManager;
    private int moneyEarned = 0;

    public MainControllerImpl(ViewGameController viewController) throws IOException, ParseException {
        this.player = PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get();
        this.viewController = viewController;
        this.collManager = new CollisionManagerImpl(getBlocks(), TOP, LEFT, BOTTOM, RIGHT);

        Observer<Ball> checkCollision = (source, arg) -> {
            if(!arg.isAbleToCollide()) {
                return;
            }
            collManager.updateBlocks(getBlocks());
            Optional<CollisionDetectedImpl> cdO = collManager.checkCollision(arg);
            if(cdO.isPresent()){
                CollisionDetectedImpl cd = cdO.get();
                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                    if(arg.isInsideAnotherObject()) {
                        return;
                    }
                    viewController.blockHit(cd.getBlocks().get(), 0);
                    arg.insideAnotherObject();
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
                arg.notInsideAnotherObject();
            }
        };

        Observer<Set<? extends Ball>> endLaunchControl = (source, argument) -> {
            try{
                allBallsBackToHome();
            } catch(IOException e){
                Logger.error("ERROR_MAINCONTROLLER! Error occurred while balls turning back");
                e.printStackTrace();
            }
        };

        ballsController = new BallsControllerBuilderImpl().addType(BallsControllerBuilder.Type.MULTI_THREAD)
                                                        .addBallsBuilder(new BallBuilderImpl()
                                                                .addDamage(STANDARD_DAMAGE)
                                                                .setRadius(getRadius())
                                                                .addMovementObserver(checkCollision)
                                                                .addStartSpeed(START_SPEED)
                                                                .addSpeedLimit(LIMIT_SPEED)
                                                                .addIncrementSpeedStep(INCREMENT_STEP)
                                                        )
                                                        .addEndLaunchObserver(endLaunchControl)
                                                        .addPause(BallsControllerBuilder.Pause.PAUSE)
                                                        .addInitialBalls(INITIAL_BALLS)
                                                        .addMinusAngleDegrees(MINUS_ANGLE_DEGREE)
                                                        .addNumberOfStepBetweenBalls(STEP_BETWEEN_BALLS)
                                                        .addTime(TimeType.EFFECTIVE_TIME)
                                                        .addTimeMeasures(TimeConverterUnit.SECOND)
                                                        .addStartPosition(new Point2DImpl(START_X,TOP-getRadius()))
                                                        .addTimeInterval(TIME_INTERVAL)
                                                        .build();
        this.gameThread = new GameThreadImpl() {
            @Override
            public void run() {
                while(true){
                    if(this.isEndGame())
                        break;
                    if(!this.isPause()){
                        try {
                            sleep(TIME_INTERVAL);
                            newGameCycle();
                        } catch (InterruptedException e) {
                            Logger.info("INFO_MAINCONTROLLER! Main thread is interrupted");
                        }
                    } else {
                        Logger.info("INFO_MAINCONTROLLER! Game is paused");
                        this.waitEndPause();
                    }
                }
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

    @Override
    public int getRadius() {
        return this.player.getCurrentBallRadius();
    }

    @Override
    public Point2D getBallsStartPosition() {
        return new Point2DImpl(START_X,TOP-getRadius());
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
    public int getPlayerBestScore() throws IOException, ParseException {
        return PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().get().getBestScore();
    }

    @Override
    public void launch(){
        if(this.gameThread.isStarted()){
            this.gameThread.resumeGame();
        } else {
            this.gameThread.start();
        }
        this.gameState = GameState.WAIT_END_LAUNCH;
    }

    private boolean isLaunchPossible() {
        if(this.gameState != GameState.READY_TO_LAUNCH)
            return false;
        return true;
    }

    @Override
    public void notifyHittedBlocks(List<Shape> blocks) {
        int damage = this.ballsController.getBalls().stream().findAny().get().getDamage();
        this.viewController.blockHit(blocks, damage);
    }

    @Override
    public void incrementMoney() {
        this.moneyEarned ++;
    }

    @Override
    public void newGameCycle(){
        this.ballsController.getBalls().forEach((i -> {
            Logger.info("INFO_MAINCONTROLLER! Ball: "+i+"Position: "+i.getPosition()+" - Vector: "+i.getDirection());
        }));
        this.viewController.drawBalls(this.ballsController.getBalls().stream().map(i -> i.getPosition()).collect(Collectors.toSet()));
    }

    @Override
    public void addBall() {
        this.ballsController.addBall();
    }

    @Override
    public void setPositionLaunch(Vector2D vector) {
        if(ballsController.isValidLaunch(vector) && this.isLaunchPossible()){
            this.launch();
            this.ballsController.launchBalls(vector);
        } else {
            Logger.info("INFO_MAINCONTROLLER! Incorrect vector launch or impossible to launch");
        }
    }

    @Override
    public Set<Ball> getBalls() {
        return this.ballsController.getBalls();
    }

    @Override
    public List<Shape> getBlocks() {
        var blocks = this.viewController.getMyBlock();
        return blocks;
    }

    /**
     * This method is called when all balls are came back to the start point
     * @throws IOException Throws IOException if any error occurred
     */
    private void allBallsBackToHome() throws IOException {
        this.newGameCycle();
        this.gameThread.pauseGame();
        this.gameState = GameState.READY_TO_LAUNCH;
        viewController.newLine();
    }

    @Override
    public void gameOver(){
        this.gameThread.endThread();
    }

    @Override
    public void pauseGame() {
        this.oldGameState = this.gameState;
        this.gameState = GameState.PAUSED;
        this.gameThread.pauseGame();
        this.ballsController.pause();
    }

    @Override
    public void restartGame() {
        this.gameState = this.oldGameState;
        this.gameThread.resumeGame();
        this.ballsController.restart();
    }

}
