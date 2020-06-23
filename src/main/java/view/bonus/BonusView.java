package view.bonus;

import element.Point2D;
import model.bonusblock.BonusBlock;

public interface BonusView {

    /**
     *
     * @return the radius of the bonus.
     */
    double getRadius();

    /**
     *
     * @return the position of the ball.
     */
    Point2D getPosition();

    /**
     * Set the position of the bonus.
     *
     * @param newPos the new position.
     */
    void setPosition(Point2D newPos);

    /**
     *
     * @return the logic bonus rapresenting the BonusView
     */
    BonusBlock getLogicBonus();

}
