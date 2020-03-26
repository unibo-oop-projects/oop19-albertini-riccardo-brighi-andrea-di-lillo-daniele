package controllers.Ball;

import Model.Ball.Ball;

import java.util.Set;

public interface LaunchControllerFactory {

    /**
     * @param balls        the set of ball to launch
     * @param thread       the thread of the ball
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchController singleThreadBallLaunch(Set<Ball> balls, Thread thread, Object lock);

    /**
     * @param balls        the set of ball to launch
     * @param thread       the thread of the ball
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    LaunchController singleThreadBallLaunchWithInterval(Set<Ball> balls, Thread thread, long timeInterval, Object lock);
}
