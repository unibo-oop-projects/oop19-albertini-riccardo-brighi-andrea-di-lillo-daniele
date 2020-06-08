package view.bonus;

import element.Point2D;

public interface BonusView {

    double getRadius();

    Point2D getPosition();

    boolean ishitted();

    void setPosition(Point2D newPos);
}
