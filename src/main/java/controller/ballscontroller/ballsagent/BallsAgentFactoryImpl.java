package controller.ballscontroller.ballsagent;

import model.ball.Ball;
import element.Point2D;

import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public class BallsAgentFactoryImpl implements BallsAgentFactory {
    @Override
    public BallsAgent standardBallMovement(final Set<Ball> balls, final Point2D startPosition, final long timeInterval) {
        return new BallsAgent() {

            Optional<Point2D> startPoint = Optional.of(startPosition);
            Optional<Point2D> endPoint = Optional.empty();

            @Override
            public void move() {
                while (balls.stream().noneMatch(Ball::isStationary)) {
                    for (final Ball ball : balls) {
                        if (ball.isStationary()) {
                            setEndPoint(ball.getPosition());
                            this.groupBall(ball);
                        } else {
                            ball.moveByTime(timeInterval);
                        }
                    }
                }
            }

            @Override
            public void setEndPoint(final Point2D endPoint) {
                if (this.endPoint.isEmpty()) {
                    this.endPoint = Optional.of(endPoint);
                }
            }

            @Override
            public Optional<Point2D> getStartPoint() {
                return this.startPoint;
            }

            @Override
            public Optional<Point2D> getEndPoint() {
                return this.endPoint;
            }

            @Override
            public void groupBall(final Ball ball) {
                if (endPoint.isEmpty()) {
                    throw new IllegalStateException();
                }
                if (ball.isStationary() && !ball.getPosition().equals(endPoint.get())) {
                    ball.setDirection(endPoint.get().subtraction(ball.getPosition()));
                    ball.setDestination(endPoint.get());
                }
                if (this.areBallsStationary()) {
                    startPoint = endPoint;
                    endPoint = Optional.empty();
                }
            }

            @Override
            public boolean areBallsStationary() {
                return balls.stream().allMatch(Ball::isStationary);
            }
        };
    }

    @Override
    public BallsAgentPause standardThreadBallMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.standardThreadBallPauseMovement(balls, startPoint, timeInterval));
    }

    @Override
    public BallsAgentPause standardThreadBallPauseMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return threadBallPauseMovement(balls, startPoint, timeInterval, i -> timeInterval);
    }

    @Override
    public BallsAgentPause effectiveTimeThreadBallMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return new BallsAgentThreadNoPause(this.effectiveTimeThreadBallPauseMovement(balls, startPoint, timeInterval));
    }

    @Override
    public BallsAgentPause effectiveTimeThreadBallPauseMovement(final Set<Ball> balls, final Point2D startPoint, final long timeInterval) {
        return threadBallPauseMovement(balls, startPoint, timeInterval, UnaryOperator.identity());
    }

    private BallsAgentPause threadBallPauseMovement(final Set<Ball> balls, final Point2D startPosition, final long timeInterval, final UnaryOperator<Long> calculateTime) {
        return new BallsAgentThread() {

            private Optional<Point2D> startPoint = Optional.of(startPosition);

            @Override
            public Optional<Point2D> getStartPoint() {
                return this.startPoint;
            }

            @Override
            public void groupBall(final Ball ball) {
                if (this.getEndPoint().isEmpty()) {
                    throw new IllegalStateException();
                }
                if (!ball.getPosition().equals(this.getEndPoint().get())) {
                    ball.setDirection(this.getEndPoint().get().subtraction(ball.getPosition()));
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
                while (true) {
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
                        balls.stream()
                                .filter(i -> !i.isStationary())
                                .forEach(i -> i.moveByTime(calculateTime.apply(interval)));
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
        };
    }
}
