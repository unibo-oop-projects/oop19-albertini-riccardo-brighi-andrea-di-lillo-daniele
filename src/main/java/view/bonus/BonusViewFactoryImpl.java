package view.bonus;

import element.Point2D;

public class BonusViewFactoryImpl implements  BonusViewFactory {
    @Override
    public BonusViewImpl bonusBlock(Point2D position, double radius, String img) {
        return new BonusViewImpl(position, radius, img);
    }
}
