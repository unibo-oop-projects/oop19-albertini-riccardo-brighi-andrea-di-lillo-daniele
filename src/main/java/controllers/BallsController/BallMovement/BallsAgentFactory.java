package controllers.BallsController.BallMovement;

import Model.Ball.Ball;
import elements2D.Point2D;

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

    BallsAgentThread standardThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentThread standardThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    /**
     *
     * @param balls the set of balls to move
     * @param startPoint the start point
     * @param timeInterval the time to wait for a movement
     * @return a sequential BallAgent
     */

    BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);
}
