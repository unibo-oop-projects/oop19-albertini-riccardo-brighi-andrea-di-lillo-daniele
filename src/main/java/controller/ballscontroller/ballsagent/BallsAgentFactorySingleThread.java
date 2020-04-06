package controller.ballscontroller.ballsagent;

import controller.ballscontroller.PauseThread;
import element.Point2D;
import model.ball.Ball;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public class BallsAgentFactorySingleThread extends BallsAgentFactoryAbstract {


    private static class BallsAgentThread extends PauseThread implements BallsAgent {

        private Optional<Point2D> endPoint = Optional.empty();
        private Optional<Point2D> startPoint;
        private final Set<Ball> balls = new HashSet<>();
        private final UnaryOperator<Long> calculateTime;
        private final long timeInterval;

        BallsAgentThread(final Point2D start, final long timeInterval, final UnaryOperator<Long> time) {
            this.startPoint = Optional.of(start);
            this.calculateTime = time;
            this.timeInterval = timeInterval;
        }


        @Override
        public Optional<Point2D> getStartPoint() {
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
            if (this.areBallsStationary() && startPoint.isEmpty()) {
                startPoint = this.getEndPoint();
                this.resetEndPoint();
            }
        }

        @Override
        public void run() {
            long lastUpdate = System.currentTimeMillis();
            while (!this.isEndGame()) {
                synchronized (this) {
                    if (this.isPause()) {
                        try {
                            this.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        lastUpdate = System.currentTimeMillis();
                    }
                }
                final long time = System.currentTimeMillis();
                final long interval = time - lastUpdate;
                synchronized (balls) {
                    balls.removeIf(Ball::isStationary);
                    balls.forEach(ball -> ball.moveByTime(calculateTime.apply(interval)));
                }
                lastUpdate = time;
                try {
                    Thread.sleep(timeInterval);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (this.areBallsStationary()) {
                    this.over();
                }
            }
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
    protected final BallsAgent ballPauseAgent(final Point2D startPosition, final long timeInterval, final UnaryOperator<Long> calculateTime) {
        return new BallsAgentThread(startPosition, timeInterval, calculateTime);
    }
}
