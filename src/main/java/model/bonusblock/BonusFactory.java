package model.bonusblock;

import element.Point2D;

public interface BonusFactory {

    BonusBlock random(Point2D pos);

    BonusBlock coin(Point2D pos);

    BonusBlock addBall(Point2D pos);

    BonusBlock horizontal(Point2D pos);

    BonusBlock vertical(Point2D pos);

}
