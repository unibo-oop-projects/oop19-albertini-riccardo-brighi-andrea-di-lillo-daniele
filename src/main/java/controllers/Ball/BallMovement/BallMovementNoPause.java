package controllers.Ball.BallMovement;

public class BallMovementNoPause implements BallMovement {

    private final BallMovement ballMovement;

    public BallMovementNoPause(BallMovement ballMovement) {
        this.ballMovement = ballMovement;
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
        ballMovement.move();
    }

    @Override
    public boolean isPause() {
        return ballMovement.isPause();
    }

    @Override
    public boolean isOver() {
        return ballMovement.isOver();
    }
}
