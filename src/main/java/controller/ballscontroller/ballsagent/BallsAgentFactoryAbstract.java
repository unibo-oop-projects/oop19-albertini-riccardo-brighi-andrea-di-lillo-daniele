package controller.ballscontroller.ballsagent;

import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import element.Point2D;

public abstract class BallsAgentFactoryAbstract implements BallsAgentFactory {
    @Override
    public final BallsAgent ballAgent(final Point2D startPoint, final TimeConverter timeConverter, final long timeInterval, final Time time) {
        return new BallsAgentThreadNoPause(this.pauseBallAgent(startPoint, timeConverter, timeInterval, time));
    }

    @Override
    public final BallsAgent pauseBallAgent(final Point2D startPoint, final TimeConverter timeConverter, final long timeInterval, final Time time) {
        return ballPauseAgent(startPoint, timeConverter, timeInterval, time);
    }

    /**
     * @param startPosition the star position
     * @param timeConverter the unit to converter
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallAgentPause
     */
    protected abstract BallsAgent ballPauseAgent(Point2D startPosition, TimeConverter timeConverter, long timeInterval, Time calculateTime);

}

