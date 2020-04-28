package controller.ballscontroller.ballsagent;

import controller.ballscontroller.*;
import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import model.ball.Ball;

import java.util.HashSet;
import java.util.Set;

public class BallsAgentFactorySingleThread extends BallsAgentFactoryAbstract {


    private static class BallsAgentThread extends MoveThread implements BallsAgentInternal {

        private final Set<Ball> balls = new HashSet<>();


        BallsAgentThread(final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
            super(calculateTime, timeConverter, timeInterval);
        }

        @Override
        protected void move(final double interval) {
            synchronized (balls) {
                balls.removeIf(Ball::isStationary);
                balls.forEach(ball -> ball.moveByTime(interval));
            }
        }

        @Override
        protected synchronized boolean conditionOver() {
            return balls.isEmpty() || balls.stream().allMatch(Ball::isStationary);
        }

        @Override
        public final void move(final Ball ball) {
            if (this.isOver()) {
                this.start();
            }
            synchronized (this) {
                this.balls.add(ball);
            }
        }

        @Override
        public MoveThread getBallThread(final Ball ball) {
            return this;
        }

        @Override
        public Set<Ball> getBalls() {
            return this.balls;
        }
    }

    @Override
    protected final BallsAgentInternal ballsAgentInternal(final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
        return new BallsAgentThread(timeConverter, timeInterval, calculateTime);
    }
}
