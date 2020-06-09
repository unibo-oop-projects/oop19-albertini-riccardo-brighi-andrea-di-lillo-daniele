package view.bonus;

import element.Point2D;
import model.bonusblock.BonusBlock;

public class BonusViewFactoryImpl implements  BonusViewFactory {
    @Override
    public BonusViewImpl bonusBlock(BonusBlock block) {
        return new BonusViewImpl(block);
    }
}
