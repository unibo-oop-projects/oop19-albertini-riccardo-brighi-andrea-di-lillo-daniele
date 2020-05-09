package controller.ballscontroller.ballsagent;

import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import element.Point2D;

public interface BallsAgentFactory {

    /**
     * @param startPoint    the start point
     * @param timeConverter the unit to convert
     * @param timeInterval  the time to wait for a movement
     * @param time          the time of time interval calculation
     * @return a BallAgent
     */

    BallsAgent unPauseBallsAgent(Point2D startPoint, TimeConverter timeConverter, long timeInterval, Time time);

    /**
     * @param startPoint    the start point
     * @param timeConverter the unit to convert
     * @param timeInterval  the time to wait for a movement
     * @param time          the time of time interval calculation
     * @return a BallAgent with pause
     */

    BallsAgent pauseBallsAgent(Point2D startPoint, TimeConverter timeConverter, long timeInterval, Time time);

}
