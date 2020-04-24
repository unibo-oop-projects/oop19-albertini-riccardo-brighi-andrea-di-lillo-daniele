package controller.ballscontroller.ballsagent;

import controller.ballscontroller.Time;
import element.Point2D;

public interface BallsAgentFactory {

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @param time         the time of time interval calculation
     * @return a BallAgent
     */

    BallsAgent ballAgent(Point2D startPoint, long timeInterval, Time time);

    /**
     * @param startPoint   the start point
     * @param timeInterval the time to wait for a movement
     * @param time         the time of time interval calculation
     * @return a BallAgent with pause
     */

    BallsAgent pauseBallAgent(Point2D startPoint, long timeInterval, Time time);

}
