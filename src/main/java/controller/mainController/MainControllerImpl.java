package controller.mainController;

import controller.ViewGameController;
import controller.ballscontroller.BallsController;
import controller.ballscontroller.BallsControllerBuilder;
import controller.ballscontroller.BallsControllerBuilderImpl;
import element.Elements;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.ball.BallBuilderImpl;
import model.block.Block;
import model.ball.Ball;
import model.block.BlockView;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import model.player.Player;
import org.tinylog.Logger;
import utility.Observer;
import utility.Source;
import javafx.util.Pair;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class MainControllerImpl implements MainController{

    enum GameState{
        PAUSED,
        WAIT_END_LAUNCH,
        READY_TO_LAUNCH
    }

    private Optional<Player> player;
    private int currentScore;
    private Map<Pair<Integer, Integer>, Block> blocks;
    private BallsController ballsController;
    private GameState gameState;
    private GameState oldGameState;
    private ViewGameController gameController;
    private Supplier<MainController> sup;
    private CollisionImpl collisionManager;
    private int moneyEarned = 0;

    public MainControllerImpl(ViewGameController gameController){
        //TODO fillare con argomenti corretti
        System.getProperties().list(System.out);

        this.collisionManager = new CollisionImpl();
        this.gameController = gameController;

        Observer<Ball> checkCollision = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball arg) {
                CollisionDetectedImpl cd = collisionManager.checkCollision(arg).get();

                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                    //TODO politiche di gestione bonus
                }
                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                    arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                    cd.getBlocks().get();
                    notifyHittedBlocks(cd.getBlocks().get());
                }
                if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                    arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                }
                if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isEmpty()){
                    arg.collision(null, null);
                    arg.setDirection(Elements.VECTOR_NULL);
                }
            }
        };

        Observer<Set<? extends Ball>> endLaunchControl = new Observer<Set<? extends Ball>>() {
            @Override
            public void update(Source<? extends Set<? extends Ball>> source, Set<? extends Ball> argument) {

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
                                                                .setRadius(1)
                                                                .addMovementObserver(checkCollision)
                                                                .addStartSpeed(1)
                                                                .addStartPosition(new Point2DImpl(0,0))
                                                                .addStopObserver(stopObserver)
                                                        )
                                                        .addEndLaunchObserver(endLaunchControl)
                                                        .addPause(BallsControllerBuilder.Pause.PAUSE)
                                                        .addInitialBalls(1)
                                                        .addMinusAngleDegrees(20.0)
                                                        .addNumberOfStepBetweenBalls(1)
                                                        .addTime(BallsControllerBuilder.Time.EFFECTIVE_TIME)
                                                        .addTimeInterval(1)
                                                        .addStartPosition(new Point2DImpl(0,0))
                                                        .build();
    }

    @Override
    public Optional<Point2D> getStartPosition(){

        return Optional.of(new Point2DImpl(150,410));
    }

    public void Launch(){
        this.gameState = GameState.WAIT_END_LAUNCH;
    }

    @Override
    public boolean isLaunchPossible() {
        return false;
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
        return false;
    }

    @Override
    public int getScore() {
        return 0;
    }

    @Override
    public void incrementScore() {
        this.gameController.incrementPointLabel();
    }

    @Override
    public void addMoney(int money) throws IOException {
        this.moneyEarned ++;
    }

    public Set<Point2D> getBallsPosition(){
        return this.ballsController.getBalls().stream().map(i -> i.getPosition()).collect(Collectors.toSet());
    }

    @Override
    public void addBall() {

    }

    @Override
    public void setPositionLaunch(Vector2D vector) {
        //TODO controllare vettore
        ballsController.launchBalls(vector);
    }

    @Override
    public Point2D getInitialPositionLaunch() {
        //TODO
        return new Point2DImpl(0,0);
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
    public List<Ball> getBalls() {
        return null;
    }

    @Override
    public List<Shape> getBlocks() {
        var blocks = this.gameController.getMyBlock();
        this.collisionManager.updateBlocks(blocks.entrySet().stream()
                                            .map(i -> i.getKey().getKey()).collect(Collectors.toList()));

        return blocks.entrySet().stream()
                .map(i -> i.getKey().getKey()).collect(Collectors.toList());
    }

    @Override
    public void allBallsBackToHome() {
        //TODO decidere cosa fare quando le palline sono tornate tutte in campo
        this.gameState = GameState.READY_TO_LAUNCH;
        getBlocks();
    }

    @Override
    public void pauseGame() {
        this.gameState = GameState.PAUSED;
        this.oldGameState = this.gameState;
        //this.ballsController.pause();
    }

    @Override
    public void restartGame() {
        this.gameState = oldGameState;
        //this.ballsController.restart();
    }

    @Override
    public boolean isPaused() {
        return false;
    }

    @Override
    public void updateBlocks() {
        //TODO gestione blocchi
    }
}
