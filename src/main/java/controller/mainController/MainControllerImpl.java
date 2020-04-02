package controller.mainController;

import controller.BLKController;
import controller.ballscontroller.BallsController;
import model.block.Block;
import model.block.BlockImpl;
import model.ball.Ball;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import model.player.Player;
import utility.Observer;
import utility.Source;
import javafx.util.Pair;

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

    public MainControllerImpl(){

    }

    public MainControllerImpl(BLKController gameController){
        this.gameController = gameController;
    }

    @Override
    public boolean isLaunchPossible() {
        return false;
    }

    @Override
    public void notifyHittedBlocks(List<Block> blocks) {
        for(Block p : blocks){
            this.gameController.blockHit(p.getPosx(), p.getPosy());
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
    public void addScore() {

    }

    @Override
    public void addMoney(int money) {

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
        return null;
    }

    @Override
    public void allBallsBackToHome() {
        //TODO decidere cosa fare quando le palline sono tornate tutte in campo
    }


    @Override
    public void setBallsObservers() {
        //TODO modificare e aggiornare
        CollisionImpl collController = new CollisionImpl();

        Observer checkCollision = new Observer<Ball>() {
            @Override
            public void update(Source source, Ball arg) {
                CollisionDetectedImpl cd = collController.checkCollision(arg).get();

                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isEmpty() && cd.getNewDirection().isEmpty()){
                    //TODO politiche di gestione bonus
                }
                if(cd.getBlocks().isPresent() && cd.getNewCenterPosition().isPresent() && cd.getNewDirection().isPresent()){
                    arg.collision(cd.getNewCenterPosition().get(), cd.getNewDirection().get());
                    notifyHittedBlocks(cd.getBlocks().get());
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
    }

    @Override
    public void pauseGame() {
        this.ballsController.pause();
    }

    @Override
    public void restartGame() {
        this.ballsController.restart();
    }

    @Override
    public boolean isPaused() {
        return false;
    }

    @Override
    public void updateBlocks() {

    }
}
