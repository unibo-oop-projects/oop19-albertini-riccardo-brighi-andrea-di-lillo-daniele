package controllers.BallsController;

public abstract class PauseThread extends Thread implements Pause {

    private volatile boolean pause = false;
    private boolean isOver = true;

    @Override
    synchronized public void start() {
        this.isOver = false;
        if (!this.isAlive()) {
            super.start();
        } else {
            this.notify();
        }

    }


    @Override
    synchronized public void restart() {
        if (!this.isOver) {
            this.pause = false;
            this.notify();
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
    synchronized public boolean isPause() {
        return this.pause;
    }

    @Override
    public boolean isOver() {
        return isOver;
    }

    synchronized protected void over() {
        this.isOver = true;
        try {
            this.wait();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
