package utility;

public abstract class GameThreadImpl extends Thread{

    private volatile boolean isPaused = false;
    private volatile boolean isOver = true;
    private volatile boolean gameOver = false;
    int s = 0;

    public synchronized void increment() {
        s++;
    }

    public synchronized int getS(){
        return this.s;
    }

    public synchronized void start(int s) {
        this.s = s;
        this.isOver = false;
        if (!this.isAlive()) {
            super.start();
        } else {
            this.notifyAll();
        }
    }

    public synchronized void resumeGame() {
        if (this.isOver) {
            this.isOver = false;
        }
        this.isPaused = false;
        this.notifyAll();
    }

    public synchronized void pauseGame() {
        if (!this.isOver) {
            this.isPaused = true;
            this.interrupt();
        }
    }

    protected synchronized void waitEndPause() {
        this.isOver = true;
        while (this.isOver) {
            try {
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void endLaunch() {
        this.gameOver = true;
        this.interrupt();
        this.notifyAll();
    }

    public synchronized boolean isEndGame() {
        return this.gameOver;
    }

    public synchronized boolean isPause() {
        return this.isPaused;
    }

    public synchronized boolean isOver() {
        return this.isOver;
    }

}
