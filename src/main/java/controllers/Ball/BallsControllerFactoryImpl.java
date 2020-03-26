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

    private LaunchControllerFactory launchControllerFactory = new LaunchControllerFactoryImpl();

    @Override
    public BallsController standardBallsController(final BallBuilder builder, Set<Observer<BallsController>> endLaunch, Point2D startPoint, final Object lock) {
        if (Objects.isNull(builder) || Objects.isNull(endLaunch) || Objects.isNull(startPoint)) {
            throw new IllegalArgumentException();
        }
        Source<BallsController> ballsStop = new SourceImpl<>();
        ballsStop.addAllObservers(endLaunch);

        return new BallsController() {


            private Optional<Point2D> startLaunchPoint = Optional.of(startPoint);
            private Optional<Point2D> endLaunchPoint = Optional.empty();
            private volatile boolean pause = false;
            private final long timeInterval = 20;
            private final Set<Ball> balls = new HashSet<>();

            private Thread ballsMovementThread = new Thread(() -> {
                long lastUpdate = System.currentTimeMillis();
                while (!(this.pause || this.areBallsStationary())) {
                    synchronized (lock) {
                        final long time = System.currentTimeMillis();
                        final long interval=(time - lastUpdate)/4;//create one with timeInterval for test
                        System.out.println(interval);
                        balls.stream()
                                .filter(i -> !i.isStationary())
                                .forEach(i -> i.moveByTime(timeInterval));
                        lastUpdate = time;
                    }
                    try {
                        Thread.sleep(timeInterval);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

            });

            private LaunchController ballsLaunchControllerThread = launchControllerFactory.singleThreadBallLaunchWithInterval(balls, ballsMovementThread, timeInterval * 2, lock);

            {
                builder.addStopObserver((source, arg) -> {
                    synchronized (lock) {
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
                    }
                });

                balls.add(builder.setStartPosition(startPoint).build());
            }


            @Override
            public void launchBalls(double x, double y) throws IllegalStateException {
                Vector2D startVector = new Point2DImpl(x, y).subtraction(startLaunchPoint.orElseThrow(IllegalStateException::new));
                if (!this.areBallsStationary()) {
                    throw new IllegalStateException();
                }
                ballsLaunchControllerThread.setVector(startVector);
                ballsLaunchControllerThread.launch();

            }

            private void addBallImpl() {
                synchronized (lock) {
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
                ballsLaunchControllerThread.pause();
            }

            @Override
            public void restart() {
                this.pause = false;
                ballsMovementThread.start();
                ballsLaunchControllerThread.restart();
            }

            @Override
            public Set<Ball> getBalls() {
                synchronized (lock) {
                    return Set.copyOf(balls);
                }
            }

            @Override
            public boolean areBallsStationary() {
                synchronized (lock) {
                    return balls.stream().allMatch(Ball::isStationary);
                }
            }
        };
    }
}
