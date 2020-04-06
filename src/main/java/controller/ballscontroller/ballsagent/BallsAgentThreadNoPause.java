package controller.ballscontroller.ballsagent;

import element.Point2D;
import model.ball.Ball;

import java.util.Optional;

public class BallsAgentThreadNoPause implements BallsAgent {

    private final BallsAgent ballsAgent;

    public BallsAgentThreadNoPause(final BallsAgent ballsAgent) {
        this.ballsAgent = ballsAgent;
    }

    @Override
    public final void restart() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void pause() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void endGame() {
        this.ballsAgent.endGame();
    }

    @Override
    public final void move(final Ball ball) {
        ballsAgent.move(ball);
    }

    @Override
    public final boolean isPause() {
        return ballsAgent.isPause();
    }

    @Override
    public final boolean isOver() {
        return ballsAgent.isOver();
    }

    @Override
    public final boolean isEndGame() {
        return this.ballsAgent.isEndGame();
    }

    @Override
    public final void setEndPoint(final Point2D endPoint) {
        ballsAgent.setEndPoint(endPoint);
    }

    @Override
    public final Optional<Point2D> getStartPoint() {
        return ballsAgent.getStartPoint();
    }

    @Override
    public final Optional<Point2D> getEndPoint() {
        return ballsAgent.getEndPoint();
    }

    @Override
    public final void groupBall(final Ball ball) {
        ballsAgent.groupBall(ball);
    }

    @Override
    public final boolean areBallsStationary() {
        return ballsAgent.areBallsStationary();
    }

    @Override
    public final boolean areBallsGrouped() {
        return this.ballsAgent.areBallsGrouped();
    }
}
