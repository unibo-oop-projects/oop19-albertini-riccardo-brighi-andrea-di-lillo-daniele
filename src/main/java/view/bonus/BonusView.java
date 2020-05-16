package view.bonus;

import element.Point2D;

public interface BonusView {

    public double getRadius();

    public Point2D getPosition();

    public boolean ishitted();

    public void setPosition(Point2D newPos);
}
