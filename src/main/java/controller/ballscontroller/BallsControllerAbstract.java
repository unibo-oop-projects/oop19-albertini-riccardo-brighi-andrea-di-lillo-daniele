package controller.ballscontroller;

import controller.ballscontroller.ballsagent.BallsAgent;
import controller.ballscontroller.launch.ErroneousVectorException;
import controller.ballscontroller.launch.LaunchController;
import element2d.Point2DImpl;
import element2d.Vector2D;
import model.ball.Ball;
import model.ball.BallBuilder;
import utility.RangeFactoryImpl;
import utility.Source;

import java.util.Set;

public abstract class BallsControllerAbstract<L extends LaunchController, B extends BallsAgent> implements BallsController {

    private final Source<Set<? extends Ball>> ballsStop;
    private final Set<Ball> balls;
    private final BallBuilder builder;
    private final L launchController;
    private final B ballsAgent;

    protected BallsControllerAbstract(final BallBuilder builder, final Source<Set<? extends Ball>> endLaunch, final Set<Ball> balls, final L launchController, final B ballsAgent, final int startBalls) {
        this.balls = balls;
        this.ballsStop = endLaunch;
        this.launchController = launchController;
        this.ballsAgent = ballsAgent;
        this.builder = builder.addStopObserver((source, arg) -> {
            ballsAgent.setEndPoint(arg.getPosition());
            ballsAgent.groupBall(arg);
            if (ballsAgent.areBallsStationary()) {
                ballsStop.notifyObservers(balls);
            }
        });
        for (final int i : new RangeFactoryImpl().standardRange(startBalls)) {
            balls.add(this.builder.setStartPosition(ballsAgent.getStartPoint().orElseThrow(IllegalStateException::new)).build());
        }
    }

    @Override
    public void launchBalls(final double x, final double y) throws IllegalStateException, ErroneousVectorException {
        final Vector2D startVector = new Point2DImpl(x, y).subtraction(this.ballsAgent.getStartPoint().orElseThrow(IllegalStateException::new));
        if (!this.areBallsStationary()) {
            throw new IllegalStateException();
        }
        this.launchController.setVector(startVector);
        this.launchController.launch();
    }

    private void addBallImpl() {
        synchronized (balls) {
            balls.add(builder
                    .setStartPosition(this.ballsAgent.getStartPoint()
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
    public Set<Ball> getBalls() {
        synchronized (balls) {
            return Set.copyOf(balls);
        }
    }

    @Override
    public boolean areBallsStationary() {
        synchronized (balls) {
            return this.ballsAgent.areBallsStationary();
        }
    }
}
