package controller.ballscontroller.ballsagent;

import controller.ballscontroller.PauseThread;
import controller.ballscontroller.Time;
import controller.ballscontroller.TimeConverter;
import element.Point2D;
import model.ball.Ball;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class BallsAgentFactorySingleThread extends BallsAgentFactoryAbstract {


    private static class BallsAgentThread extends PauseThread implements BallsAgent {

        private Point2D startPoint;
        private Optional<Point2D> endPoint = Optional.empty();
        private final Set<Ball> balls = new HashSet<>();
        private final Time calculateTime;
        private final long timeInterval;
        private final TimeConverter timeConverter;
        private long lastUpdate;


        BallsAgentThread(final Point2D start, final TimeConverter timeConverter, final long timeInterval, final Time time) {
            this.startPoint = start;
            this.calculateTime = time;
            this.timeInterval = timeInterval;
            this.timeConverter = timeConverter;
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
        public void run() {
            lastUpdate = System.currentTimeMillis();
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
                    balls.forEach(ball -> ball.moveByTime(timeConverter
                            .getTimeFromMillisecondToSelected(calculateTime
                                    .getElapsedTime(timeInterval, interval))));
                }
                lastUpdate = time;
                try {
                    Thread.sleep(timeInterval);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (this.balls.isEmpty() || this.areBallsStationary()) {
                    this.over();
                }
            }
        }

        @Override
        public void restart() {
            super.restart();
            lastUpdate = System.currentTimeMillis();
        }

        @Override
        public void over() {
            super.over();
            lastUpdate = System.currentTimeMillis();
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
