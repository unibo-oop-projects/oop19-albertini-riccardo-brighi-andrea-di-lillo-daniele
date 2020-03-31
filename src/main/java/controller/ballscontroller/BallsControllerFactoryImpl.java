package controller.ballscontroller;

import controller.ballscontroller.ballsagent.BallsAgentFactory;
import controller.ballscontroller.ballsagent.BallsAgentFactoryImpl;
import controller.ballscontroller.ballsagent.BallsAgentPause;
import controller.ballscontroller.launch.LaunchControllerFactory;
import controller.ballscontroller.launch.LaunchControllerFactoryImpl;
import controller.ballscontroller.launch.LaunchControllerPause;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import model.ball.Ball;
import model.ball.BallBuilder;
import utility.Observer;
import utility.Source;
import utility.SourceImpl;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Deprecated
public class BallsControllerFactoryImpl implements BallsControllerFactory {

    private final LaunchControllerFactory launchControllerFactory = new LaunchControllerFactoryImpl();
    private final BallsAgentFactory ballsAgentFactory = new BallsAgentFactoryImpl();

    @Override
    public BallsController standardBallsController(final BallBuilder builder, final Set<Observer<Set<? extends Ball>>> endLaunch, final Point2D startPoint) {
        if (Objects.isNull(builder) || Objects.isNull(endLaunch) || Objects.isNull(startPoint)) {
            throw new IllegalArgumentException();
        }
        final Source<Set<? extends Ball>> ballsStop = new SourceImpl<>();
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
        balls.add(builder.addStartPosition(startPoint).build());
        return new BallsController() {
            @Override
            public boolean isValidLaunch(final double x, final double y) {
                final Vector2D startVector = new Point2DImpl(x, y).subtraction(ballsAgentThread.getStartPoint().orElseThrow(IllegalStateException::new));
                return ballsLaunchController.isValidVector(startVector);
            }

            @Override
            public void launchBalls(final double x, final double y) {
                if (!this.areBallsStationary() || this.isValidLaunch(x, y)) {
                    throw new IllegalStateException();
                }
                final Vector2D startVector = new Point2DImpl(x, y).subtraction(ballsAgentThread.getStartPoint().orElseThrow(IllegalStateException::new));
                ballsLaunchController.setVector(startVector);
                ballsLaunchController.launch();

            }

            private void addBallImpl() {
                synchronized (balls) {
                    balls.add(builder
                            .addStartPosition(ballsAgentThread.getStartPoint()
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
