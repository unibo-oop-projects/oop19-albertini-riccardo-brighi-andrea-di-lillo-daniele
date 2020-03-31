package controller.ballscontroller;

import controller.ballscontroller.ballsagent.BallsAgent;
import controller.ballscontroller.launch.LaunchController;
import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import model.ball.Ball;
import model.ball.BallBuilder;
import utility.Observer;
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
            if (ballsAgent.areBallsStationary() && this.areAllBallsInPlace(arg.getPosition())) {
                ballsStop.notifyObservers(balls);
            }
        });
        for (final int i : new RangeFactoryImpl().standardRange(startBalls)) {
            balls.add(this.builder
                    .addStartPosition(ballsAgent.getStartPoint()
                            .orElseThrow(IllegalStateException::new))
                    .build());
        }
    }

    private boolean areAllBallsInPlace(final Point2D point2D) {
        return balls.stream().allMatch(i -> i.getPosition().equals(point2D));
    }

    @Override
    public boolean isValidLaunch(final double x, final double y) {
        final Vector2D startVector = new Point2DImpl(x, y)
                .subtraction(this.ballsAgent.getStartPoint()
                        .orElseThrow(IllegalStateException::new));
        return launchController.isValidVector(startVector);
    }

    @Override
    public void launchBalls(final double x, final double y) {
        if (!this.areBallsStationary() || this.isValidLaunch(x, y)) {
            throw new IllegalStateException();
        }
        final Vector2D startVector = new Point2DImpl(x, y)
                .subtraction(this.ballsAgent.getStartPoint()
                        .orElseThrow(IllegalStateException::new));
        this.launchController.setVector(startVector);
        this.launchController.launch();
    }

    private void addBallImpl() {
        synchronized (balls) {
            balls.add(builder
                    .addStartPosition(this.ballsAgent.getStartPoint()
                            .orElseThrow(IllegalStateException::new))
                    .build());
        }
    }

    @Override
    public void addBall() {
        if (this.areBallsStationary()) {
            this.addBallImpl();
        } else {
            ballsStop.addObserver(new Observer<>() {
                @Override
                public void update(final Source<? extends Set<? extends Ball>> source, final Set<? extends Ball> argument) {
                    addBallImpl();
                    source.removeObserver(this);
                }
            });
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
