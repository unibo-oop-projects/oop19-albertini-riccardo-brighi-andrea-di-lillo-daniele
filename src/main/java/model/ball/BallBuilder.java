package model.ball;

import utility.Observer;
import element2d.Point2D;

public interface BallBuilder {

    /**
     * @return the ball build with the param add
     * @throws IllegalStateException if there isn't any start position
     */

    Ball build() throws IllegalStateException;

    /**
     * @param radius the radius of the ball
     * @return a BallBuilder
     * @throws IllegalArgumentException if the radius is minus or equals to 0
     */

    BallBuilder setRadius(final double radius) throws IllegalArgumentException;

    /**
     * @param damage the damage of the ball
     * @return a BallBuilder
     * @throws IllegalArgumentException if the damage is minus or equals to 0
     */

    BallBuilder setDamage(final int damage) throws IllegalArgumentException;

    /**
     * @param startSpeed the start speed of the ball
     * @return a BallBuilder
     * @throws IllegalArgumentException if the spped is minus or equals to 0
     */

    BallBuilder setStartSpeed(final int startSpeed) throws IllegalArgumentException;

    /**
     * @param startPosition the start position of the ball
     * @return a BallBuilder
     * @throws IllegalArgumentException if the start position is null
     */

    BallBuilder setStartPosition(final Point2D startPosition) throws IllegalArgumentException;

    /**
     * @param observer the observer to add
     * @return a BallBuilder
     */

    BallBuilder addMovementObserver(final Observer<Ball> observer);

    /**
     * @param observer the observer to add
     * @return a BallBuilder
     */

    BallBuilder addStopObserver(final Observer<Ball> observer);
}
