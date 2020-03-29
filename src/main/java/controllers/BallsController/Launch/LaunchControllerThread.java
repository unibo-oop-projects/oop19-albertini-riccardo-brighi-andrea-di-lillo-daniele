package controllers.BallsController.Launch;

import controllers.BallsController.PauseThread;
import elements2D.Vector2D;

import java.util.Optional;

public abstract class LaunchControllerThread extends PauseThread implements LaunchControllerPause {
    private Optional<Vector2D> direction = Optional.empty();


    @Override
    public void setVector(Vector2D direction) throws IllegalArgumentException {
        if (direction.isNullVector() || direction.getYComponent() <= 0) {
            throw new IllegalArgumentException();
        }
        this.direction = Optional.of(direction);
    }

    /**
     * @return the actual vector of the launch if presents or else an optional empty
     */
    protected Optional<Vector2D> getDirection() {
        return direction;
    }

    @Override
    public void launch() throws IllegalStateException {
        this.start();
    }

    @Override
    public void start() {
        if (this.direction.isEmpty()) {
            throw new IllegalStateException();
        }
        super.start();
    }

    /**
     * set the end of the launch
     */
    protected void launchOver() {
        this.direction = Optional.empty();
        this.over();
    }
}
