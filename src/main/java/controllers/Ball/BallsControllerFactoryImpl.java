package controllers.Ball;

import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import Utility.*;
import controllers.Ball.BallMovement.BallsAgentFactory;
import controllers.Ball.BallMovement.BallsAgentFactoryImpl;
import controllers.Ball.BallMovement.BallsAgentThread;
import controllers.Ball.Launch.LaunchControllerFactory;
import controllers.Ball.Launch.LaunchControllerFactoryImpl;
import controllers.Ball.Launch.LaunchControllerThread;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class BallsControllerFactoryImpl implements BallsControllerFactory {

    private LaunchControllerFactory launchControllerFactory = new LaunchControllerFactoryImpl();
    private BallsAgentFactory ballsAgentFactory = new BallsAgentFactoryImpl();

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
            private final long timeInterval = 20;
            private final Set<Ball> balls = new HashSet<>();

            private BallsAgentThread ballsAgentThread = ballsAgentFactory.effectiveTimeThreadBallPauseMovement(this.balls, this.timeInterval, lock);

            private LaunchControllerThread ballsLaunchController = launchControllerFactory.standardThreadPauseBallLaunch(balls, ballsAgentThread, timeInterval * 2, lock);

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
                ballsLaunchController.setVector(startVector);
                ballsLaunchController.launch();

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
                ballsLaunchController.pause();
                ballsAgentThread.pause();
            }

            @Override
            public void restart() {
                ballsLaunchController.restart();
                ballsAgentThread.restart();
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
