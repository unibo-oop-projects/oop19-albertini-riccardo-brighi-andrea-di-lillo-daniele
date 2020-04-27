package controller.ballscontroller.Time;

public enum TimeConverterUnit implements TimeConverter {
    MILLISECOND(1.0),
    SECOND(1000.0);

    private final double scale;

    TimeConverterUnit(double scale) {
        this.scale = scale;
    }

    @Override
    public double getTimeFromMillisecondToSelected(double millisecond) {
        return millisecond / this.scale;
    }

    @Override
    public double getTimeToMillisecondFromSelected(double time) {
        return time * this.scale;
    }
}
