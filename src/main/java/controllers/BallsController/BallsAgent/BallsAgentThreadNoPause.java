package controllers.BallsController.BallsAgent;

import Model.Ball.Ball;
import elements2D.Point2D;

import java.util.Optional;

public class BallsAgentThreadNoPause implements BallsAgentPause {

    private final BallsAgentPause ballsAgent;

    public BallsAgentThreadNoPause(BallsAgentPause ballsAgent) {
        this.ballsAgent = ballsAgent;
    }

    @Override
    public void restart() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override
    public void pause() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override
    public void move() {
        ballsAgent.move();
    }

    @Override
    public boolean isPause() {
        return ballsAgent.isPause();
    }

    @Override
    public boolean isOver() {
        return ballsAgent.isOver();
    }

    @Override
    public void setEndPoint(Point2D endPoint) {
        ballsAgent.setEndPoint(endPoint);
    }

    @Override
    public Optional<Point2D> getStartPoint() throws IllegalStateException {
        return ballsAgent.getStartPoint();
    }

    @Override
    public Optional<Point2D> getEndPoint() throws IllegalStateException {
        return ballsAgent.getEndPoint();
    }

    @Override
    public void groupBall(Ball ball) {
        ballsAgent.groupBall(ball);
    }

    @Override
    public boolean areBallsStationary() {
        return ballsAgent.areBallsStationary();
    }
}
