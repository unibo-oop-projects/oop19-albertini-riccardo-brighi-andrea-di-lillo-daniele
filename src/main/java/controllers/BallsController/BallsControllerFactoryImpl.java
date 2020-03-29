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
    public BallsController standardBallsController(final BallBuilder builder, Set<Observer<Set<? extends Ball>>> endLaunch, Point2D startPoint) {
        if (Objects.isNull(builder) || Objects.isNull(endLaunch) || Objects.isNull(startPoint)) {
            throw new IllegalArgumentException();
        }
        Source<Set<? extends Ball>> ballsStop = new SourceImpl<>();
        ballsStop.addAllObservers(endLaunch);
        final Set<Ball> balls = new HashSet<>();
        final long timeInterval = 20;
        final BallsAgentPause ballsAgentThread = ballsAgentFactory.standardThreadBallPauseMovement(balls, startPoint, timeInterval);
        final LaunchControllerPause ballsLaunchController = launchControllerFactory.standardThreadPauseBallLaunch(balls, ballsAgentThread, timeInterval * 2);
        builder.addStopObserver((source, arg) -> {
            ballsAgentThread.setEndPoint(arg.getPosition());
            ballsAgentThread.groupBall(arg);
            if (ballsAgentThread.areBallsStationary()) {
                ballsStop.notifyObservers(balls);
            }
        });
        balls.add(builder.setStartPosition(startPoint).build());
        return new BallsController() {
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
                return ballsAgentThread.isPause() || ballsLaunchController.isPause();
            }

            @Override
            public Set<Ball> getBalls() {
                synchronized (balls) {
                    return Set.copyOf(balls);
                }
            }

            @Override
            public boolean areBallsStationary() {
                return ballsAgentThread.areBallsStationary();
            }
        };
    }
}
