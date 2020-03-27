package controllers.Ball.Launch;

import elements2D.Vector2D;

public class LaunchControllerNoPause implements LaunchController {

    private final LaunchController thread;

    public LaunchControllerNoPause(LaunchController thread) {
        this.thread = thread;
    }

    @Override
    public void setVector(Vector2D direction) throws IllegalArgumentException {
        thread.setVector(direction);
    }

    @Override
    public void launch() throws IllegalStateException {
        thread.launch();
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
        return thread.isPause();
    }

    @Override
    public boolean isOver() {
        return thread.isOver();
    }
}
