package controller.ballscontroller.launch;

import controller.ballscontroller.ballsagent.BallsAgentPause;
import model.ball.Ball;

import java.util.Set;

public interface LaunchControllerFactory {

    /**
     * @param balls            the set of ball to launch
     * @param movementInterval the interval between the launch of a ball and the next one
     * @return a LaunchController
     */

    LaunchController standardBallLaunch(final Set<Ball> balls, final double movementInterval);

    /**
     * @param balls        the set of ball to launch
     * @param ballsAgent   the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @return a Launch based on the class Thread
     */

    LaunchControllerPause standardThreadBallLaunch(final Set<Ball> balls, final BallsAgentPause ballsAgent, final long timeInterval);

    /**
     * @param balls        the set of ball to launch
     * @param ballsAgent   the class of the ball movement
     * @param timeInterval the interval between the launch of a ball and the next one
     * @return a Launch based on the class Thread
     */

    LaunchControllerPause standardThreadPauseBallLaunch(final Set<Ball> balls, final BallsAgentPause ballsAgent, final long timeInterval);
}
