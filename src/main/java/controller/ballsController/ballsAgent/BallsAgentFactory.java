package controller.ballsController.ballsAgent;

import model.ball.Ball;
import element2D.Point2D;

import java.util.Set;

public interface BallsAgentFactory {

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgent standardBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause standardThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause standardThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause effectiveTimeThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentPause effectiveTimeThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);
}
