package model.bonusBlock;

import element.Point2D;

public interface BonusBlock  {

    public void setPosition(Point2D p);

    public Point2D getPosition();

    public double getRadius();

    public String getImg();

    public void hitted();

}
