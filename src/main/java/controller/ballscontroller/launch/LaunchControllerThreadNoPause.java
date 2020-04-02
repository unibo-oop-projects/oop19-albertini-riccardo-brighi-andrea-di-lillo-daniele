package controller.ballscontroller.launch;

import element.Vector2D;

public class LaunchControllerThreadNoPause implements LaunchController {

    private final LaunchController thread;

    public LaunchControllerThreadNoPause(final LaunchController thread) {
        this.thread = thread;
    }

    @Override
    public final boolean isValidVector(final Vector2D v) {
        return this.thread.isValidVector(v);
    }

    @Override
    public final void setVector(final Vector2D direction) {
        this.thread.setVector(direction);
    }

    @Override
    public final void launch() {
        this.thread.launch();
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
    public void endGame() {
        this.thread.endGame();
    }

    @Override
    public final boolean isPause() {
        return this.thread.isPause();
    }

    @Override
    public final boolean isOver() {
        return this.thread.isOver();
    }

    @Override
    public boolean isEndGame() {
        return this.thread.isEndGame();
    }

}
