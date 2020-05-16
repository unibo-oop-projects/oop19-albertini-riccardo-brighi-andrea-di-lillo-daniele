package controller.ballscontroller;

import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import controller.ballscontroller.Time.Timer;
import controller.ballscontroller.Time.TimerImpl;

public abstract class MoveThread extends PauseThread {

    private final Timer timer;
    private final long timeInterval;

    protected MoveThread(final Time calculateTime, final TimeConverter timeConverter, final long timeInterval) {
        this.timeInterval = timeInterval;
        this.timer = new TimerImpl(calculateTime, timeConverter, timeInterval);
    }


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
     * method to change for the ball movement
     *
     * @param interval the interval between the actual call and the previous
     */
    protected abstract void move(final double interval);

    @Override
    public synchronized void start() {
        super.start();
        this.timer.reset();
    }

    @Override
    public synchronized void restart() {
        super.restart();
        this.timer.reset();
    }
}
