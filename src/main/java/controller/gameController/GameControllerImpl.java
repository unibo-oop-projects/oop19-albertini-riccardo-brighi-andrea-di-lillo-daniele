package controller.gameController;

import controller.mainController.MainController;
import controller.viewgameController.ViewGameController;
import controller.viewgameController.ViewGameControllerImpl;
import element.Point2DImpl;
import javafx.scene.Node;
import javafx.scene.shape.Shape;
import model.block.BlockView;
import model.bonusBlock.BonusBlock;
import model.bonusBlock.BonusFactory;
import model.bonusBlock.BonusFactoryImpl;
import utility.Observer;
import utility.Source;
import view.bonus.BonusViewFactoryImpl;

import java.util.*;

public class GameControllerImpl implements GameController {

    MainController mainController;

    ViewGameController viewGameController;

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

        Map<BonusFactoryImpl.bonusType, Observer<BonusBlock>> bonusMap = new HashMap<BonusFactoryImpl.bonusType, Observer<BonusBlock>>(){
            {
                put(BonusFactoryImpl.bonusType.ADDBALL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        addBall();
                    }
                });

                put(BonusFactoryImpl.bonusType.COIN, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        addCoin();
                    }
                });

                put(BonusFactoryImpl.bonusType.HORIZONTAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        viewGameController.rowHit(argument.getPosition().getY());
                    }
                });

                put(BonusFactoryImpl.bonusType.VERTICAL, new Observer<BonusBlock>() {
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
        return new BlockView(x, y, amount);
    }

    public Shape newBonusBlock(double x, double y) {
        return new BonusViewFactoryImpl().bonusBlock(
                new Point2DImpl(x, y),
                10,
                "",
                bonus.random(new Point2DImpl(x, y))
        );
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
        for (Node elem : this.viewGameController.getMyBlock()) {
            if (elem instanceof BlockView)
                if (this.viewGameController.getPosition((Shape)elem).getY() == ((lastRow * 50) + this.headerY+ ((Shape) elem).getStrokeWidth()/2)) {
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
