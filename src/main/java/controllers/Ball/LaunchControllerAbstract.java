package controllers.Ball;

import elements2D.Vector2D;

import java.util.Optional;

public abstract class LaunchControllerAbstract extends Thread implements LaunchController {
    private Optional<Vector2D> direction = Optional.empty();
    private volatile boolean pause = false;
    private boolean isLaunchOver = true;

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
    public void restart() {
        if (!this.isLaunchOver) {
            this.pause = false;
            this.start();
        }
    }

    @Override
    public void pause() {
        if (!this.isLaunchOver) {
            this.pause = true;
            this.interrupt();
        }
    }

    @Override
    public boolean isPause() {
        return this.pause;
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
        this.isLaunchOver = false;
        super.start();
    }

    @Override
    public boolean isLaunchOver() {
        return isLaunchOver;
    }

    /**
     * set the end of the launch
     */
    protected void launchOver() {
        this.isLaunchOver = true;
        this.direction = Optional.empty();
    }
}
