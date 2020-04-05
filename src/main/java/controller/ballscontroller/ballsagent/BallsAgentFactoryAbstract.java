package controller.ballscontroller.ballsagent;

import controller.ballscontroller.PauseThread;
import element.Point2D;
import model.ball.Ball;

import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public abstract class BallsAgentFactoryAbstract implements BallsAgentFactory {
    @Override
    public final BallsAgent standardBallAgent(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.standardPauseBallAgent(balls, startPoint, timeInterval));
    }

    @Override
    public final BallsAgent standardPauseBallAgent(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return ballPauseAgent(balls, startPoint, timeInterval, i -> timeInterval);
    }

    @Override
    public final BallsAgent effectiveBallAgent(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.effectiveTimePauseBallAgent(balls, startPoint, timeInterval));
    }

    @Override
    public final BallsAgent effectiveTimePauseBallAgent(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return ballPauseAgent(balls, startPoint, timeInterval, UnaryOperator.identity());
    }

    /**
     * @param balls         the set of balls to move
     * @param startPosition the star position
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallAgentPause
     */
    protected abstract BallsAgent ballPauseAgent(Set<Ball> balls, Point2D startPosition, long timeInterval, UnaryOperator<Long> calculateTime);

    protected abstract static class BallsAgentThread extends PauseThread implements BallsAgent {

        private Optional<Point2D> endPoint = Optional.empty();

        @Override
        public final void move() {
            this.start();
        }

        @Override
        public final synchronized void setEndPoint(final Point2D endPoint) {
            if (this.endPoint.isEmpty()) {
                this.endPoint = Optional.of(endPoint);
            }
        }

        @Override
        public final synchronized Optional<Point2D> getEndPoint() {
            return endPoint;
        }

        /**
         * reset the endPoint.
         */
        protected synchronized void resetEndPoint() {
            this.endPoint = Optional.empty();
        }
    }
}

