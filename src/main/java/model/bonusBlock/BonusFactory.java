package model.bonusBlock;

import element.Point2D;

public interface BonusFactory {

    public BonusBlock random(Point2D pos);

    public BonusBlock bouncing(Point2D pos);

    public BonusBlock addBall(Point2D pos);

    public BonusBlock horizontal(Point2D pos);

    public BonusBlock vertical(Point2D pos);

}
