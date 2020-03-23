package controllers.Ball;

import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import Utility.*;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class BallsControllerFactoryImpl implements BallsControllerFactory {
    @Override
    public BallsController standardBallsController(final BallBuilder builder, Set<Observer<BallsController>> endLaunch, Point2D startPoint) {
        if (Objects.isNull(builder) || Objects.isNull(endLaunch) || Objects.isNull(startPoint)) {
            throw new IllegalArgumentException();
        }
        Source<BallsController> ballsStop = new SourceImpl<>();
        ballsStop.addAllObservers(endLaunch);

        return new BallsController() {


            private Optional<Point2D> startLaunchPoint = Optional.of(startPoint);
            private Optional<Point2D> endLaunchPoint = Optional.empty();
            private boolean pause = false;
            private final long timeInterval = 20;
            private final Set<Ball> balls = new HashSet<>();

            {
                builder.addStopObserver((source, arg) -> {
                    if (endLaunchPoint.isEmpty()) {
                        endLaunchPoint = Optional.of(arg.getPosition());
                    } else {
                        if (!arg.getPosition().equals(endLaunchPoint.get())) {
                            arg.setDirection(endLaunchPoint.get().subtraction(arg.getPosition()));
                            arg.setDestination(endLaunchPoint.get());
                        }
                    }
                    if (this.areBallsStationary()) {
                        this.startLaunchPoint = endLaunchPoint;
                        this.endLaunchPoint = Optional.empty();
                        ballsStop.notifyObservers(this);
                    }
                });

                balls.add(builder.setStartPosition(startPoint).build());
            }

            private Thread ballsMovementThread = new Thread(() -> {
                while (!this.pause || this.areBallsStationary()) {
                    synchronized (balls) {
                        balls.stream()
                                .filter(i -> !i.isStationary())
                                .forEach(i -> i.moveByTime(timeInterval));
                    }
                    try {
                        Thread.sleep(timeInterval);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

            });


            @Override
            public void launchBalls(double x, double y) throws IllegalStateException {
                Vector2D startVector = new Point2DImpl(x, y).subtraction(startLaunchPoint.orElseThrow(IllegalStateException::new));
                if (!this.areBallsStationary()) {
                    throw new IllegalStateException();
                }
                new Thread(() -> {
                    boolean startThread = false;
                    for (final Ball ball : balls) {
                        synchronized (balls) {
                            ball.setDirection(startVector);
                        }
                        if (!startThread) {
                            startThread = true;
                            ballsMovementThread.start();
                        }
                        try {
                            Thread.sleep(timeInterval * 2);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            }

            private void addBallImpl() {
                synchronized (balls) {
                    balls.add(builder
                            .setStartPosition(this.startLaunchPoint
                                    .orElseThrow(IllegalStateException::new))
                            .build());
                }
            }

            @Override
            public void addBall() {
                if (this.areBallsStationary()) {
                    this.addBallImpl();
                } else {
                    ballsStop.addObserver((source, arg) -> this.addBallImpl());
                }
            }

            @Override
            public void pause() {
                this.pause = true;
            }

            @Override
            public void restart() {
                this.pause = false;
                ballsMovementThread.start();
            }

            @Override
            public Set<Ball> getBalls() {
                synchronized (balls) {
                    return Set.copyOf(balls);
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
