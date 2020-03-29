package controllers.BallsController.Launch;

import elements2D.Vector2D;

public class LaunchControllerThreadNoPause extends LaunchControllerThread {

    private final LaunchControllerThread thread;

    public LaunchControllerThreadNoPause(LaunchControllerThread thread) {
        this.thread = thread;
    }

    @Override
    public void setVector(Vector2D direction) throws IllegalArgumentException {
        this.thread.setVector(direction);
    }

    @Override
    public void launch() throws IllegalStateException {
        this.thread.launch();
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
    public boolean isPause() {
        return this.thread.isPause();
    }

    @Override
    public boolean isOver() {
        return this.thread.isOver();
    }

    @Override
    public void start(){
        this.thread.start();
    }
}
