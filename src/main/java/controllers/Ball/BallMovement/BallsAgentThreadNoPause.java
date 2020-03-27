package controllers.Ball.BallMovement;

public class BallsAgentNoPause implements BallsAgent {

    private final BallsAgent ballsAgent;

    public BallsAgentNoPause(BallsAgent ballsAgent) {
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
}
