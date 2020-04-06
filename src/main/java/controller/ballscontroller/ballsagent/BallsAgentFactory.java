package controller.ballscontroller.ballsagent;

import element.Point2D;

public interface BallsAgentFactory {

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a BallAgent
     */

    BallsAgent standardBallAgent(Point2D startPoint, long timeInterval);

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a BallAgent with pause
     */

    BallsAgent standardPauseBallAgent(Point2D startPoint, long timeInterval);

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a BallAgent with effective time
     */

    BallsAgent effectiveBallAgent(Point2D startPoint, long timeInterval);

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @return a BallAgent with pause and effective
     */

    BallsAgent effectiveTimePauseBallAgent(Point2D startPoint, long timeInterval);

}
