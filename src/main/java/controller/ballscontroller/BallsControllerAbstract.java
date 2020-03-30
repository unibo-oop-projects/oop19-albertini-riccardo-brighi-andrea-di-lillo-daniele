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

    protected BallsControllerAbstract(BallBuilder builder, Source<Set<? extends Ball>> endLaunch, Set<Ball> balls, L launchController, B ballsAgent, int startBalls) {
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
        for (int i : new RangeFactoryImpl().standardRange(startBalls)) {
            balls.add(this.builder.setStartPosition(ballsAgent.getStartPoint().orElseThrow(IllegalStateException::new)).build());
        }
    }

    @Override
    public void launchBalls(double x, double y) throws IllegalStateException, ErroneousVectorException {
        Vector2D startVector = new Point2DImpl(x, y).subtraction(this.ballsAgent.getStartPoint().orElseThrow(IllegalStateException::new));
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
        return Set.copyOf(balls);
    }

    @Override
    public boolean areBallsStationary() {
        return this.ballsAgent.areBallsStationary();
    }
}
