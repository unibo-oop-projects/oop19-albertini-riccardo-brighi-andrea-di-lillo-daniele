package model.bonusBlock;

import element.Point2D;

public interface BonusBlock  {

    void setPosition(Point2D p);

    Point2D getPosition();

    double getRadius();

    BonusType getType();

    void hitted();

}
