package controller.ballscontroller.ballsagent;

import controller.ballscontroller.Time;
import element.Point2D;

import java.util.function.UnaryOperator;

public abstract class BallsAgentFactoryAbstract implements BallsAgentFactory {
    @Override
    public final BallsAgent ballAgent(final Point2D startPoint, final long timeInterval, final Time time) {
        return new BallsAgentThreadNoPause(this.pauseBallAgent(startPoint, timeInterval, time));
    }

    @Override
    public final BallsAgent pauseBallAgent(final Point2D startPoint, final long timeInterval, final Time time) {
        return ballPauseAgent(startPoint, timeInterval, time);
    }

    /**
     * @param startPosition the star position
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallAgentPause
     */
    protected abstract BallsAgent ballPauseAgent(Point2D startPosition, long timeInterval, Time calculateTime);

}

