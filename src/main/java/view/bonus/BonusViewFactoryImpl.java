package view.bonus;

import element.Point2D;
import model.bonusBlock.BonusBlock;

public class BonusViewFactoryImpl implements  BonusViewFactory {
    @Override
    public BonusViewImpl bonusBlock(Point2D position, double radius, String img, BonusBlock block) {
        return new BonusViewImpl(position, radius, img, block);
    }
}
