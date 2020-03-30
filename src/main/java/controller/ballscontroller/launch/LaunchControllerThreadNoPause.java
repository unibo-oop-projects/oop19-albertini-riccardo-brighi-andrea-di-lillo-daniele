package controller.ballscontroller.launch;

import element2d.Vector2D;

public class LaunchControllerThreadNoPause implements LaunchControllerPause {

    private final LaunchControllerPause thread;

    public LaunchControllerThreadNoPause(final LaunchControllerPause thread) {
        this.thread = thread;
    }

    @Override
    public void setVector(final Vector2D direction) throws IllegalArgumentException, ErroneousVectorException {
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

}
