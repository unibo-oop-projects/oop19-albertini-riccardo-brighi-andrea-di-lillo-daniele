package controller.ballscontroller.ballsagent;

import controller.ballscontroller.PauseThread;
import element2d.Point2D;

import java.util.Optional;

public abstract class BallsAgentThread extends PauseThread implements BallsAgentPause {

    private Optional<Point2D> endPoint = Optional.empty();

    @Override
    public void move() {
        this.start();
    }

    @Override
    synchronized public void setEndPoint(final Point2D endPoint) {
        if (this.endPoint.isEmpty()) {
            this.endPoint = Optional.of(endPoint);
        }
    }

    @Override
    public Optional<Point2D> getEndPoint() throws IllegalStateException {
        return endPoint;
    }

    /**
     * reset the endPoint
     */
    synchronized protected void resetEndPoint() {
        this.endPoint = Optional.empty();
    }
}
