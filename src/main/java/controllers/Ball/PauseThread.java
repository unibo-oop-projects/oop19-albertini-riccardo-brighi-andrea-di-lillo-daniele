package controllers.Ball;

public abstract class PauseThread extends Thread implements Pause {

    private volatile boolean pause = false;
    private boolean isOver = true;

    @Override
    public void start() {
        this.isOver = false;
        super.start();
    }


    @Override
    public void restart() {
        if (!this.isOver) {
            this.pause = false;
            this.start();
        }
    }

    @Override
    public void pause() {
        if (!this.isOver) {
            this.pause = true;
            this.interrupt();
        }
    }

    @Override
    public boolean isPause() {
        return this.pause;
    }

    @Override
    public boolean isOver() {
        return isOver;
    }

    protected void over() {
        this.isOver = true;
    }
}
