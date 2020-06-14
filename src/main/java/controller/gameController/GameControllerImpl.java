package controller.gameController;

import controller.mainController.MainController;
import controller.viewgameController.ViewGameController;
import controller.viewgameController.ViewGameControllerImpl;
import element.Point2DImpl;
import javafx.scene.shape.Shape;
import model.bonusblock.BonusBlock;
import model.bonusblock.BonusFactory;
import model.bonusblock.BonusFactoryImpl;
import utility.Observer;
import utility.Source;
import view.block.BlockViewImpl;
import view.bonus.BonusView;
import view.bonus.BonusViewImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Random;

public class GameControllerImpl implements GameController {

    private MainController mainController;

    private ViewGameController viewGameController;

    private BonusFactory bonus;

    private final int maxBlockOnLine = 7;
    private final int differenceBonusNormal = 25;
    private final double headerY = 120;

    private static final double DEFAULT_X_STEP = 50;

    /**
     * @return value of maxBlockOnLine
     * this method is a getter of maxBlockOnLine.
     */
    public int getMaxBlockOnLine() {
        return maxBlockOnLine;
    }

    /**
     * @return value of differenceBonusNormal
     * this method is a getter of differenceBonusNormal.
     */
    public int getDifferenceBonusNormal() {
        return differenceBonusNormal;
    }
    /**
     * @return value of headerY
     * this method is a getter of headerY.
     */
    public double getHeaderY() {
        return headerY;
    }

    public GameControllerImpl() { }

    public GameControllerImpl(final MainController mainController, final ViewGameControllerImpl viewGameController) {
        this.mainController = mainController;
        this.viewGameController = viewGameController;

        Map<BonusFactoryImpl.BonusType, Observer<BonusBlock>> bonusMap = new HashMap<BonusFactoryImpl.BonusType, Observer<BonusBlock>>() {
            {
                put(BonusFactoryImpl.BonusType.ADDBALL, new Observer<BonusBlock>() {
                    @Override
                    public void update(final Source<? extends BonusBlock> source, final BonusBlock argument) {
                        addBall();
                    }
                });

                put(BonusFactoryImpl.BonusType.COIN, new Observer<BonusBlock>() {
                    @Override
                    public void update(final Source<? extends BonusBlock> source, final BonusBlock argument) {
                        addCoin();
                    }
                });

                put(BonusFactoryImpl.BonusType.HORIZONTAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(final Source<? extends BonusBlock> source, final BonusBlock argument) {
                        viewGameController.rowHit(argument.getPosition().getY());
                    }
                });

                put(BonusFactoryImpl.BonusType.VERTICAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(final Source<? extends BonusBlock> source, final BonusBlock argument) {
                        viewGameController.columnHit(argument.getPosition().getX());
                    }
                });
            }
        };

        bonus = new BonusFactoryImpl(bonusMap);
    }

    /**
     * @return true if yes, false if no
     * this method tells us if it's time to create a new block or not.
     */
    public boolean setNormalBlock() {
        return new Random().nextInt(100) % 2 == 0;
    }

    /**
     * @return true if yes, false if no
     * this method tells us if it's time to create a new bonus block or not.
     */
    public boolean setBonusBlock() {
        return new Random().nextInt(100) % 10 == 0;
    }

    /**
     * @param x position x of the normal block
     * @param y position y of the normal block
     * @param amount how much block got hit
     * @return new normal block
     * allows you to create a new normal block.
     */
    public Shape newNormalBlock(final double x, final double y, final int amount) {
        return new BlockViewImpl(x, y, amount);
    }

    /**
     * @param x position x of the bonus block
     * @param y position y of the bonus block
     * @return new bonus block
     * allows you to create a new bonus block.
     */
    public Shape newBonusBlock(final double x, final double y) {
        return BonusViewImpl.createBonusView(bonus.random(new Point2DImpl(x, y)));
    }

    /**
     * @param value block value of line
     * @return list of block
     * create new line of block (normal and bonus).
     */
    public List<Shape> newBlockLine(final int value) {
        List<Shape> tmpLine = new ArrayList<>();
        for (int x = 0; x < this.maxBlockOnLine * DEFAULT_X_STEP || tmpLine.size() == 0; x += DEFAULT_X_STEP) {
            if (this.setBonusBlock()) {
                tmpLine.add(this.newBonusBlock(x + this.differenceBonusNormal, DEFAULT_X_STEP + this.headerY + this.differenceBonusNormal));
            } else if (this.setNormalBlock()) {
                tmpLine.add(this.newNormalBlock(x, DEFAULT_X_STEP + this.headerY, value));
            }
        }
        return tmpLine;
    }

    /**
     * @return true if lose, false otherwise
     * control if the match is finished.
     */
    public boolean checkLose() {
        final int lastRow = 7;
        for (Shape block : this.viewGameController.getMyBlock()) {
            if (block instanceof BlockViewImpl) {
                if (this.viewGameController.getPosition(block).getY() == ((lastRow * DEFAULT_X_STEP) + this.headerY + (block).getStrokeWidth() / 2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * this method calls the method of maincontroller
     * and add coin for the player.
     */
    public void addCoin() {
        this.mainController.incrementMoney();
    }

    /**
     * this method calls the method of maincontroller
     * and add ball for the player.
     */
    public void addBall() {
        this.mainController.addBall();
    }

}
