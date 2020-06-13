package utility;

public abstract class GameThreadImpl extends Thread{

    private volatile boolean isPaused = false;
    private volatile boolean isOver = true;
    private volatile boolean gameOver = false;
    private boolean isStarted = false;

    public synchronized void start() {
        this.isStarted = true;
        this.isOver = false;
        if (!this.isAlive()) {
            super.start();
        } else {
            this.resumeGame();
        }
    }

    public boolean isStarted(){
        return this.isStarted;
    }

    public synchronized void resumeGame() {
        if (this.isOver) {
            this.isOver = false;
        }
        this.isPaused = false;
        this.notifyAll();
    }

    public synchronized void pauseGame() {
        this.isPaused = true;
        this.interrupt();
    }

    public synchronized void waitEndPause() {
        this.isOver = true;
        while (this.isOver) {
            try {
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void endThread() {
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

}
