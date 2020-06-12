package model.bonusblock;

import element.Point2D;

public interface BonusBlock  {

    /**
     * Set the position of the bonus.
     *
     * @param p the new position.
     */
    void setPosition(Point2D p);

    /**
     *
     * @return the position of the ball.
     */
    Point2D getPosition();

    /**
     *
     * @return the {@link BonusFactoryImpl.BonusType} of the ball.
     */
    double getRadius();

    /**
     *
     * @return if the bonus is to be deleted after being hit once.
     */
    boolean isInstatDelete();

    /**
     *
     * @return the string containing the path of the image.
     */
    String getImg();

    /**
     * Notify the observer to call the appropriate method.
     */
    void hitted();

}
