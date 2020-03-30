package controller.mainController;

import model.ball.Ball;
import model.Block.Block;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import model.player.Player;
import utility.Observer;
import utility.Source;
import javafx.util.Pair;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MainControllerImpl implements MainController{

    private Optional<Player> player;
    private int currentScore;
    private Map<Pair<Integer, Integer>, Block> blocks;


    public MainControllerImpl(){
        CollisionImpl collController = new CollisionImpl(blocks, 0,0,0,0);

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

    }

    @Override
    public boolean isLaunchPossible() {
        return false;
    }

    @Override
    public void notifyHittedBlocks(List<Block> blocks) {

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

    }

    @Override
    public void updateGridBlocks(List<Block> newRow) {

    }

    @Override
    public List<Block> getColumnOfBlocks(int colIndex) {
        return null;
    }

    @Override
    public List<Block> getRowOfBlocks(int rowIndex) {
        return null;
    }

    @Override
    public void selectUser(String name) {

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

    }
}
