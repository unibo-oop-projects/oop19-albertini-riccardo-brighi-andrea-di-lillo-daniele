package controller.ballscontroller.Time;

import java.util.function.BiFunction;

public enum TimeType implements Time {
    EFFECTIVE_TIME((final Long interval, final Long elapsedTime) -> Double.valueOf(elapsedTime)),
    ABSTRACT_TIME((final Long interval, final Long elapsedTime) -> Double.valueOf(interval));

    private final BiFunction<Long, Long, Double> elapsedTime;

    TimeType(final BiFunction<Long, Long, Double> elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    @Override
    public double getElapsedTime(final long interval, final long elapsedTime) {
        return this.elapsedTime.apply(interval, elapsedTime);
    }
}
