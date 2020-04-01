package controller.ballscontroller.launch;

import controller.ballscontroller.PauseThread;
import element.Vector2D;

import java.util.Optional;

public abstract class LaunchControllerThread extends PauseThread implements LaunchController {
    private Optional<Vector2D> direction = Optional.empty();

    @Override
    public final void setVector(final Vector2D direction) {
        if (direction.isNullVector() || !this.isValidVector(direction)) {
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
    public final void launch() {
        this.start();
    }

    /**
     * this method start the method and throw IllegalStateException if the direction is empty.
     */
    @Override
    public void start() {
        if (this.direction.isEmpty()) {
            throw new IllegalStateException();
        }
        super.start();
    }

    /**
     * set the end of the launch.
     */
    protected void launchOver() {
        this.direction = Optional.empty();
        this.over();
    }
}
