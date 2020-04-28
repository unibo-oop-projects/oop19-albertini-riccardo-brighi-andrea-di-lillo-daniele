package controller.ballscontroller.Time;

public class TimerImpl implements Timer {

    private final Time calculateTime;
    private final TimeConverter timeConverter;
    private final long timeInterval;
    private long lastUpdate;

    public TimerImpl(final Time calculateTime, final TimeConverter timeConverter, final long timeInterval) {
        this.calculateTime = calculateTime;
        this.timeInterval = timeInterval;
        this.timeConverter = timeConverter;
    }

    @Override
    public void reset() {
        this.lastUpdate = System.currentTimeMillis();
    }

    @Override
    public double getInterval() {
        final long time = System.currentTimeMillis();
        final long interval = time - this.lastUpdate;
        this.lastUpdate = time;
        return this.timeConverter.getTimeFromMillisecondToSelected(this.calculateTime
                .getElapsedTime(this.timeInterval, interval));
    }
}
