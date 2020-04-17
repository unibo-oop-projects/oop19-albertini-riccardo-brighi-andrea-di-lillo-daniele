package controller.mainController;

import controller.BLKController;
import controller.PlayerInsertionPage;
import controller.ballscontroller.BallsController;
import controller.ballscontroller.BallsControllerBuilder;
import controller.ballscontroller.BallsControllerBuilderImpl;
import element.Point2DImpl;
import javafx.geometry.Bounds;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.ball.BallBuilderImpl;
import model.block.Block;
import model.block.BlockImpl;
import model.ball.Ball;
import model.block.BlockView;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import model.player.Player;
import model.player.PlayerFactoryImpl;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import utility.Observer;
import utility.Source;
import javafx.util.Pair;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class MainControllerImpl implements MainController{

    enum GameState{
        PAUSED,
        WAIT_END_LAUNCH,
        READY
    }

    private Optional<Player> player;
    private int currentScore;
    private Map<Pair<Integer, Integer>, Block> blocks;
    private BallsController ballsController;
    private GameState gameState;
    private BLKController gameController;
    private Supplier<MainController> sup;
    private CollisionImpl collisionManager;

    private MainControllerImpl(){

    }

    public MainControllerImpl(BLKController gameController){
        //TODO fillare con argomenti corretti
        this.collisionManager = new CollisionImpl();
        this.gameController = gameController;

        Observer checkCollision = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball arg) {
                CollisionDetectedImpl cd = collisionManager.checkCollision(arg).get();

                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                    //TODO politiche di gestione bonus
                }
                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                    arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                    //TODO gestire i blocchi colpiti passandoli a BLKController
                    cd.getBlocks().get();
                    //notifyHittedBlocks(cd.getBlocks().get());
                }
                if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                    arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                }
                if(cd.getBlocks().isEmpty() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isEmpty()){
                    arg.collision(null, null);
                    //TODO avviso bottom border colpito
                }
            }
        };

        Observer endLaunchControl = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball argument) {
                allBallsBackToHome();
            }
        };

        Observer stopObserver = new Observer<Ball>() {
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

        BlockView blw = new BlockView();
        BlockView blw1 = new BlockView();
        boolean p = blw1.equals(this.getPlaalP(blw));
        System.out.println(p);

    }

    @Override
    public boolean isLaunchPossible() {
        return false;
    }

    @Override
    public void notifyHittedBlocks(List<Block> blocks) {
        //TODO da eliminare
        for(Block p : blocks){
            this.gameController.blockHit(p.getPosx(), p.getPosy());
        }
    }

    public void notifyHittedBlockss(List<Shape> blocks) {
        //TODO da sistemare con modder: mandare shape colpito e danno subito
        for (Shape p : blocks) {

            this.gameController.blockHit((int) p.getScaleX(), (int) p.getScaleY());
        }
    }

    Rectangle getPlaalP(Rectangle rect){
        return rect;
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

    }

    @Override
    public void addBall() {

    }

    @Override
    public void setPositionLaunch(int x, int y) {
        ballsController.launchBalls(x, y);
    }

    @Override
    public void updateGridBlocks(List<Block> newRow) {
        //TODO aggiornare i blocchi in collisionManager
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
    public List<Block> getBlocks() {
        var blocks = this.gameController.getMyBlock();
        this.collisionManager.updateBlocks(blocks.entrySet().stream()
                                            .map(i -> i.getKey().getKey()).collect(Collectors.toList()));

        return blocks.entrySet().stream()
                .map(i -> i.getKey().getKey().getBi()).collect(Collectors.toList());
    }

    @Override
    public void allBallsBackToHome() {
        //TODO decidere cosa fare quando le palline sono tornate tutte in campo
    }

    @Override
    public void pauseGame() {
        //this.ballsController.pause();
    }

    @Override
    public void restartGame() {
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
