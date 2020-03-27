package controllers.Ball.Launch;

import Model.Ball.Ball;
import controllers.Ball.BallMovement.BallMovement;

import java.util.Set;

public interface LaunchControllerFactory {

    /**
     * @param balls            the set of ball to launch
     * @param ballMovement     the class of the ball movement
     * @param movementInterval the interval between the launch of a ball and the next one
     * @return a LaunchController
     */

    LaunchController standardBallLaunch(Set<Ball> balls, BallMovement ballMovement, int movementInterval);

    /**
     * @param balls        the set of ball to launch
     * @param ballMovement the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchController standardTheadBallLaunch(Set<Ball> balls, BallMovement ballMovement, long timeInterval, Object lock);

    /**
     * @param balls        the set of ball to launch
     * @param ballMovement the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchController standardThreadPauseBallLaunch(Set<Ball> balls, BallMovement ballMovement, long timeInterval, Object lock);
}
