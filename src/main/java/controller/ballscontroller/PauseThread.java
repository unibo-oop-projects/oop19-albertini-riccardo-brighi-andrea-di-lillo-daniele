package controller.ballscontroller;

public abstract class PauseThread extends Thread implements Pause {

    private volatile boolean isPause = false;
    private volatile boolean isOver = true;
    private volatile boolean isEndGame = false;

    /**
     * the method that start the thread, if the thread is already alive restart.
     */
    @Override
    public synchronized void start() {
        this.isOver = false;
        if (!this.isAlive()) {
            super.start();
        } else {
            this.notifyAll();
        }
    }


    @Override
    public final synchronized void restart() {
        if (!this.isOver) {
            this.isPause = false;
            this.notifyAll();
        }
    }

    @Override
    public final void pause() {
        if (!this.isOver) {
            this.isPause = true;
            this.interrupt();
        }
    }

    @Override
    public final synchronized boolean isPause() {
        return this.isPause;
    }

    @Override
    public final synchronized boolean isOver() {
        return this.isOver;
    }


    public final synchronized boolean isEndGame() {
        return this.isEndGame;
    }

    /**
     * set the params for the end (not definitive) for the thread, put it in pause until start.
     */
    protected synchronized void over() {
        this.isOver = true;
        while (this.isOver) {
            try {
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * set the params for the define end of the thread.
     */
    @Override
    public final synchronized void endGame() {
        this.isEndGame = true;
        this.interrupt();
        this.notifyAll();
    }
}
