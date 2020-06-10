package controller.ballscontroller;

import controller.ballscontroller.time.Time;
import controller.ballscontroller.time.TimeConverter;
import controller.ballscontroller.time.Timer;
import controller.ballscontroller.time.TimerImpl;

public abstract class MoveThread extends PauseThread {

    private final Timer timer;
    private final long timeInterval;

    protected MoveThread(final Time calculateTime, final TimeConverter timeConverter, final long timeInterval) {
        this.timeInterval = timeInterval;
        this.timer = new TimerImpl(calculateTime, timeConverter, timeInterval);
    }


    /**
     * method executed in loop, until thread is over o endGame.
     */
    @Override
    protected void loop() {
        this.move(this.timer.getInterval());
        try {
            Thread.sleep(this.timeInterval);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * @param interval the interval between the actual call and the previous
     */
    protected abstract void move(double interval);

    /**
     * start the thread and the timer.
     */
    @Override
    public synchronized void start() {
        super.start();
        this.timer.reset();
    }

    /**
     * restart the thread and the timer.
     */
    @Override
    public synchronized void restart() {
        super.restart();
        this.timer.reset();
    }
}
