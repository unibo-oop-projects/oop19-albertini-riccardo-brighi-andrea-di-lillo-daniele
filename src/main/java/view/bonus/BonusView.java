package view.bonus;

import element.Point2D;
import model.bonusblock.BonusBlock;

import java.util.Objects;

public interface BonusView {

    static BonusViewImpl createBonusView(final BonusBlock bonus) {
        if (Objects.isNull(bonus)) {
            throw new IllegalStateException();
        }
        return new BonusViewImpl(bonus);
    }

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
     * @return whether or not the bonus has beet hitted.
     */
    boolean isHitted();

    /**
     * When the bonus is hit
     *
     * @return if the bonus is deleted after being hit or not
     */
    boolean hit();

}
