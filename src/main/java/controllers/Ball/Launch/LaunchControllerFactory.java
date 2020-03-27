package controllers.Ball.Launch;

import Model.Ball.Ball;
import controllers.Ball.BallMovement.BallsAgent;

import java.util.Set;

public interface LaunchControllerFactory {

    /**
     * @param balls            the set of ball to launch
     * @param movementInterval the interval between the launch of a ball and the next one
     * @return a LaunchController
     */

    LaunchController standardBallLaunch(Set<Ball> balls, double movementInterval);

    /**
     * @param balls        the set of ball to launch
     * @param ballsAgent the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchControllerThread standardTheadBallLaunch(Set<Ball> balls, BallsAgent ballsAgent, long timeInterval, Object lock);

    /**
     * @param balls        the set of ball to launch
     * @param ballsAgent the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchControllerThread standardThreadPauseBallLaunch(Set<Ball> balls, BallsAgent ballsAgent, long timeInterval, Object lock);
}
