package controllers.BallsController.BallMovement;

import Model.Ball.Ball;
import elements2D.Point2D;

import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public class BallsAgentFactoryImpl implements BallsAgentFactory {
    @Override
    public BallsAgent standardBallMovement(Set<Ball> balls, Point2D startPosition, long timeInterval) {
        return new BallsAgent() {

            Optional<Point2D> startPoint = Optional.of(startPosition);
            Optional<Point2D> endPoint = Optional.empty();

            @Override
            public void move() {
                while (balls.stream().noneMatch(Ball::isStationary)) {
                    for (Ball ball : balls) {
                        if (ball.isStationary()) {
                            setEndPoint(ball.getPosition());
                            this.groupBalls();
                        } else {
                            ball.moveByTime(timeInterval);
                        }
                    }
                }
            }

            @Override
            public void setEndPoint(Point2D endPoint) {
                if (this.endPoint.isEmpty()) {
                    this.endPoint = Optional.of(endPoint);
                }
            }

            @Override
            public Optional<Point2D> getStartPoint() throws IllegalStateException {
                return this.startPoint;
            }

            @Override
            public Optional<Point2D> getEndPoint() throws IllegalStateException {
                return this.endPoint;
            }

            @Override
            public void groupBalls() {
                if (endPoint.isEmpty()) {
                    throw new IllegalStateException();
                }
                for (Ball ball : balls) {
                    if (ball.isStationary() && ball.getPosition().equals(endPoint.get())) {
                        ball.setDirection(endPoint.get().subtraction(ball.getPosition()));
                        ball.setDestination(endPoint.get());
                    }
                }
                if (balls.stream().allMatch(Ball::isStationary)) {
                    startPoint = endPoint;
                    endPoint = Optional.empty();
                }
            }
        };
    }

    @Override
    public BallsAgentThread standardThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval) {
        return new BallsAgentThreadNoPause(this.standardThreadBallPauseMovement(balls, startPoint, timeInterval));
    }

    @Override
    public BallsAgentThread standardThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval) {
        return threadBallPauseMovement(balls, startPoint, timeInterval, i -> timeInterval);
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval) {
        return new BallsAgentThreadNoPause(this.effectiveTimeThreadBallPauseMovement(balls, startPoint, timeInterval));
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval) {
        return threadBallPauseMovement(balls, startPoint, timeInterval, UnaryOperator.identity());
    }

    private BallsAgentThread threadBallPauseMovement(Set<Ball> balls, Point2D startPosition, long timeInterval, UnaryOperator<Long> calculateTime) {
        return new BallsAgentThread() {

            Optional<Point2D> startPoint = Optional.of(startPosition);

            @Override
            public Optional<Point2D> getStartPoint() throws IllegalStateException {
                return this.startPoint;
            }

            @Override
            public void groupBalls() {
                if (this.getEndPoint().isEmpty()) {
                    throw new IllegalStateException();
                }
                for (Ball ball : balls) {
                    if (ball.isStationary() && ball.getPosition().equals(this.getEndPoint().get())) {
                        ball.setDirection(this.getEndPoint().get().subtraction(ball.getPosition()));
                        ball.setDestination(this.getEndPoint().get());
                        if(this.isOver()){
                            this.start();
                        }
                    }
                }
                if (this.areBallsStationary()) {
                    startPoint = this.getEndPoint();
                    this.resetEndPoint();
                }
            }

            @Override
            synchronized public void run() {
                long lastUpdate = System.currentTimeMillis();
                while (true) {
                    if(this.isPause()){
                        try {
                            this.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        lastUpdate = System.currentTimeMillis();
                    }
                    final long time = System.currentTimeMillis();
                    final long interval = (time - lastUpdate);
                    balls.stream()
                            .filter(i -> !i.isStationary())
                            .forEach(i -> i.moveByTime(calculateTime.apply(interval)));
                    lastUpdate = time;
                    try {
                        Thread.sleep(timeInterval);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if(this.areBallsStationary()){
                        this.over();
                    }
                }
            }

            private boolean areBallsStationary() {
                synchronized (balls) {
                    return balls.stream().allMatch(Ball::isStationary);
                }
            }

        };
    }
}
