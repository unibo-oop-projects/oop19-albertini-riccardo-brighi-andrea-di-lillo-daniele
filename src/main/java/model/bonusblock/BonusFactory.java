package model.bonusblock;

import element.Point2D;

/**
 * The factory for the creating of the bonus
 */
public interface BonusFactory {

    /**
     * Return {@link BonusBlock} with random {@link BonusFactoryImpl.BonusType}.
     *
     * @param pos the position of the bonus.
     * @return The {@link BonusBlock} created.
     */
    BonusBlock random(Point2D pos);

    /**
     * Return a {@link BonusBlock} of type {@link BonusFactoryImpl.BonusType#COIN}.
     *
     * @param pos the position of the bonus.
     * @return The {@link BonusBlock} created.
     */
    BonusBlock coin(Point2D pos);

    /**
     * Return a {@link BonusBlock} of {@link BonusFactoryImpl.BonusType#ADDBALL}.
     *
     * @param pos the position of the bonus.
     * @return The {@link BonusBlock} created.
     */
    BonusBlock addBall(Point2D pos);

    /**
     * Return a {@link BonusBlock} of {@link BonusFactoryImpl.BonusType#HORIZONTAL}.
     *
     * @param pos the position of the bonus.
     * @return The {@link BonusBlock} created.
     */
    BonusBlock horizontal(Point2D pos);

    /**
     * Return a {@link BonusBlock} of {@link BonusFactoryImpl.BonusType#VERTICAL}.
     *
     * @param pos the position of the bonus.
     * @return The {@link BonusBlock} created.
     */
    BonusBlock vertical(Point2D pos);

}
