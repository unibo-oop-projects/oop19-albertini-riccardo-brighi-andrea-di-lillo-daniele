package controller.ballscontroller.ballsagent;

import controller.ballscontroller.*;
import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import element.Point2D;
import model.ball.Ball;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class BallsAgentFactorySingleThread extends BallsAgentFactoryAbstract {


    private static class BallsAgentThread extends MoveThread implements BallsAgent {

        private Point2D startPoint;
        private Optional<Point2D> endPoint = Optional.empty();
        private final Set<Ball> balls = new HashSet<>();


        BallsAgentThread(final Point2D start, final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
            super(calculateTime, timeConverter, timeInterval);
            this.startPoint = start;
        }


        @Override
        public Point2D getStartPoint() {
            return this.startPoint;
        }

        @Override
        public void groupBall(final Ball ball) {
            synchronized (this) {
                if (this.endPoint.isEmpty()) {
                    throw new IllegalStateException();
                }
                if (Objects.isNull(ball)) {
                    throw new IllegalArgumentException();
                }
            }
            if (!ball.getPosition().equals(this.endPoint.get())) {
                ball.setDirection(this.endPoint.get().subtraction(ball.getPosition()));
                ball.setDestination(this.getEndPoint().get());
                if (this.isOver()) {
                    this.start();
                }
            }
            if (this.areBallsStationary()) {
                startPoint = this.getEndPoint().get();
                this.resetEndPoint();
            }
        }

        @Override
        protected void move(double interval) {
            synchronized (balls) {
                balls.removeIf(Ball::isStationary);
                balls.forEach(ball -> ball.moveByTime(interval));
            }
        }

        @Override
        protected boolean conditionOver() {
            return this.balls.isEmpty() || this.areBallsStationary();
        }

        @Override
        public boolean areBallsStationary() {
            synchronized (balls) {
                return balls.stream().allMatch(Ball::isStationary);
            }
        }

        @Override
        public boolean areBallsGrouped() {
            synchronized (balls) {
                return balls.stream().map(Ball::getPosition).distinct().count() == 1;
            }
        }

        @Override
        public final void move(final Ball ball) {
            if (this.isOver()) {
                this.start();
            }
            synchronized (balls) {
                this.balls.add(ball);
            }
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

    @Override
    protected final BallsAgent ballPauseAgent(final Point2D startPosition, final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
        return new BallsAgentThread(startPosition, timeConverter, timeInterval, calculateTime);
    }
}
