package model.ball;

import utility.Observer;
import element.Point2D;

public interface BallBuilder {

    /**
     * @return the ball build with the params add
     */

    Ball build();

    /**
     * @param radius the radius of the ball
     * @return a BallBuilder
     */

    BallBuilder setRadius(double radius);

    /**
     * @param damage the damage of the ball
     * @return a BallBuilder
     */

    BallBuilder addDamage(int damage);

    /**
     * @param startSpeed the start speed of the ball
     * @return a BallBuilder
     */

    BallBuilder addStartSpeed(double startSpeed);

    /**
     * @param incrementSpeedPercent the percent of the initial speed to increment
     * @return a BallBuilder
     */
    BallBuilder addIncrementSpeed(double incrementSpeedPercent);

    /**
     * @param incrementSpeedStep the number of the step after that the speed is increment
     * @return a BallBuilder
     */
    BallBuilder addIncrementSpeedStep(int incrementSpeedStep);

    /**
     * @param speedLimit the limit of the ball speed
     * @return a BallBuilder
     */
    BallBuilder addSpeedLimit(double speedLimit);

    /**
     * @param startPosition the start position of the ball
     * @return a BallBuilder
     */

    BallBuilder addStartPosition(Point2D startPosition);

    /**
     * @param observer the observer to add
     * @return a BallBuilder
     */

    BallBuilder addMovementObserver(Observer<Ball> observer);

    /**
     * @param observer the observer to add
     * @return a BallBuilder
     */

    BallBuilder addStopObserver(Observer<Ball> observer);

    /**
     * the ball can collide with other Object.
     *
     * @return a BallBuilder
     */
    BallBuilder addBallCanCollide();

    /**
     * the ball can't collide with other Object.
     *
     * @return a BallBuilder
     */
    BallBuilder addBallCanNotCollide();
}
