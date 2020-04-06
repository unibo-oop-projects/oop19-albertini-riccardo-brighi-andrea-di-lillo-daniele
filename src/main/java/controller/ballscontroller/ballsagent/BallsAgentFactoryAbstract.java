package controller.ballscontroller.ballsagent;

import element.Point2D;

import java.util.function.UnaryOperator;

public abstract class BallsAgentFactoryAbstract implements BallsAgentFactory {
    @Override
    public final BallsAgent standardBallAgent(final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.standardPauseBallAgent(startPoint, timeInterval));
    }

    @Override
    public final BallsAgent standardPauseBallAgent(final Point2D startPoint, final long timeInterval) {
        return ballPauseAgent(startPoint, timeInterval, i -> timeInterval);
    }

    @Override
    public final BallsAgent effectiveBallAgent(final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.effectiveTimePauseBallAgent(startPoint, timeInterval));
    }

    @Override
    public final BallsAgent effectiveTimePauseBallAgent(final Point2D startPoint, final long timeInterval) {
        return ballPauseAgent(startPoint, timeInterval, UnaryOperator.identity());
    }

    /**
     * @param startPosition the star position
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallAgentPause
     */
    protected abstract BallsAgent ballPauseAgent(Point2D startPosition, long timeInterval, UnaryOperator<Long> calculateTime);

}

