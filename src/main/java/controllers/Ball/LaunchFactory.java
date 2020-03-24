package controllers.Ball;

import Model.Ball.Ball;

import java.util.Set;

public interface LaunchFactory {

    /**
     * @param balls        the set of ball to launch
     * @param thread       the thread of the ball
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    Launch singleThreadBallLaunch(Set<Ball> balls, Thread thread, Object lock);

    /**
     * @param balls        the set of ball to launch
     * @param thread       the thread of the ball
     * @param timeInterval the interval between the launch of a ball and the next one
     * @param lock         the object of the lock
     * @return a Launch based on the class Thread
     */

    Launch singleThreadBallLaunchWithInterval(Set<Ball> balls, Thread thread, long timeInterval, Object lock);
}
