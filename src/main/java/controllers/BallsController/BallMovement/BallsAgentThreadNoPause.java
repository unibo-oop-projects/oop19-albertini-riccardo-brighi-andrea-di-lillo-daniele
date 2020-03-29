package controllers.BallsController.BallMovement;

import elements2D.Point2D;

import java.util.Optional;

public class BallsAgentThreadNoPause extends BallsAgentThread {

    private final BallsAgentThread ballsAgent;

    public BallsAgentThreadNoPause(BallsAgentThread ballsAgent) {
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
    public void start() {
        ballsAgent.start();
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
    public void groupBalls() {
        ballsAgent.groupBalls();
    }

    @Override
    public void resetEndPoint() {
        ballsAgent.resetEndPoint();
    }
}
