package controller.ballscontroller.ballsagent;

import model.ball.Ball;
import element2d.Point2D;

import java.util.Set;

public interface BallsAgentFactory {

    /**
     * @param balls        the set of balls to move
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgent standardBallMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval);

    /**
     * @param balls        the set of balls to move
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause standardThreadBallMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval);

    /**
     * @param balls        the set of balls to move
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause standardThreadBallPauseMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval);

    /**
     * @param balls        the set of balls to move
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause effectiveTimeThreadBallMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval);

    /**
     * @param balls        the set of balls to move
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause effectiveTimeThreadBallPauseMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval);
}
