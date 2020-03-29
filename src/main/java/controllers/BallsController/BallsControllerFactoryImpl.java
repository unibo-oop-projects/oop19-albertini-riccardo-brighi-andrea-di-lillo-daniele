package controllers.BallsController;

import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import Utility.Observer;
import Utility.Source;
import Utility.SourceImpl;
import controllers.BallsController.BallsAgent.BallsAgentFactory;
import controllers.BallsController.BallsAgent.BallsAgentFactoryImpl;
import controllers.BallsController.BallsAgent.BallsAgentPause;
import controllers.BallsController.Launch.LaunchControllerFactory;
import controllers.BallsController.Launch.LaunchControllerFactoryImpl;
import controllers.BallsController.Launch.LaunchControllerPause;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class BallsControllerFactoryImpl implements BallsControllerFactory {

    private LaunchControllerFactory launchControllerFactory = new LaunchControllerFactoryImpl();
    private BallsAgentFactory ballsAgentFactory = new BallsAgentFactoryImpl();

    @Override
    public BallsController standardBallsController(final BallBuilder builder, Set<Observer<BallsController>> endLaunch, Point2D startPoint) {
        if (Objects.isNull(builder) || Objects.isNull(endLaunch) || Objects.isNull(startPoint)) {
            throw new IllegalArgumentException();
        }
        Source<BallsController> ballsStop = new SourceImpl<>();
        ballsStop.addAllObservers(endLaunch);
        return new BallsController() {
            private final Set<Ball> balls = new HashSet<>();
            private final long timeInterval = 20;
            private final BallsAgentPause ballsAgentThread = ballsAgentFactory.standardThreadBallPauseMovement(balls, startPoint, timeInterval);
            private final LaunchControllerPause ballsLaunchController = launchControllerFactory.standardThreadPauseBallLaunch(balls, ballsAgentThread, timeInterval * 2);

            {
                builder.addStopObserver((source, arg) -> {
                    ballsAgentThread.setEndPoint(arg.getPosition());
                    ballsAgentThread.groupBall(arg);
                    if (this.areBallsStationary()) {
                        ballsStop.notifyObservers(this);
                    }
                });
                balls.add(builder.setStartPosition(startPoint).build());
            }


            @Override
            public void launchBalls(double x, double y) throws IllegalStateException {
                Vector2D startVector = new Point2DImpl(x, y).subtraction(ballsAgentThread.getStartPoint().orElseThrow(IllegalStateException::new));
                if (!this.areBallsStationary()) {
                    throw new IllegalStateException();
                }
                ballsLaunchController.setVector(startVector);
                ballsLaunchController.launch();

            }

            private void addBallImpl() {
                synchronized (balls) {
                    balls.add(builder
                            .setStartPosition(ballsAgentThread.getStartPoint()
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
            public boolean isPaused() {
                return this.ballsAgentThread.isPause() || this.ballsLaunchController.isPause();
            }

            @Override
            public Set<Ball> getBalls() {
                synchronized (balls) {
                    return Set.copyOf(balls);
                }
            }

            @Override
            public boolean areBallsStationary() {
                return balls.stream().allMatch(Ball::isStationary);
            }
        };
    }
}
