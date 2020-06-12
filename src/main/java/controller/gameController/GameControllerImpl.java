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
import view.bonus.BonusViewFactoryImpl;

import java.util.*;

public class GameControllerImpl implements GameController {

    private MainController mainController;

    private ViewGameController viewGameController;

    private BonusFactory bonus;

    public int getMaxBlockOnLine() {
        return maxBlockOnLine;
    }

    private final int maxBlockOnLine = 7;

    public int getDifferenceBonusNormal() {
        return differenceBonusNormal;
    }

    private final int differenceBonusNormal = 25;

    public double getHeaderY() {
        return headerY;
    }

    private final double headerY = 120;

    public GameControllerImpl() { }

    public GameControllerImpl(MainController mainController, ViewGameControllerImpl viewGameController){
        this.mainController = mainController;
        this.viewGameController = viewGameController;

        Map<BonusFactoryImpl.BonusType, Observer<BonusBlock>> bonusMap = new HashMap<BonusFactoryImpl.BonusType, Observer<BonusBlock>>(){
            {
                put(BonusFactoryImpl.BonusType.ADDBALL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        addBall();
                    }
                });

                put(BonusFactoryImpl.BonusType.COIN, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        addCoin();
                    }
                });

                put(BonusFactoryImpl.BonusType.HORIZONTAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        viewGameController.rowHit(argument.getPosition().getY());
                    }
                });

                put(BonusFactoryImpl.BonusType.VERTICAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        viewGameController.columnHit(argument.getPosition().getX());
                    }
                });
            }
        };

        bonus = new BonusFactoryImpl(bonusMap);
    }

    public boolean setNormalBlock() {
        return new Random().nextInt(100) % 2 == 0;
    }

    public boolean setBonusBlock() {
        return new Random().nextInt(100) % 10 == 0;
    }

    public Shape newNormalBlock (double x, double y, int amount) {
        return new BlockViewImpl(x, y, amount);
    }

    public Shape newBonusBlock(double x, double y) {
        return new BonusViewFactoryImpl().bonusBlock(bonus.random(new Point2DImpl(x, y)));
    }

    public List<Shape> newBlockLine(int value) {
        List<Shape> tmpLine = new ArrayList<>();
        for (int x = 0; x < this.maxBlockOnLine * 50 || tmpLine.size() == 0; x += 50) {
            if (this.setBonusBlock())
                tmpLine.add(this.newBonusBlock(x + this.differenceBonusNormal, 50 + this.headerY + this.differenceBonusNormal));
            else if (this.setNormalBlock())
                tmpLine.add(this.newNormalBlock(x, 50 + this.headerY, value));
        }
        return tmpLine;
    }

    public boolean checkLose() {
        final int lastRow = 7;
        for (Shape block : this.viewGameController.getMyBlock()) {
            if (block instanceof BlockViewImpl)
                if (this.viewGameController.getPosition(block).getY() == ((lastRow * 50) + this.headerY+ (block).getStrokeWidth()/2)) {
                    return true;
                }
        }
        return false;
    }

    public void addCoin() {
        this.mainController.incrementMoney();
    }

    public void addBall() {
        this.mainController.addBall();
    }

}
