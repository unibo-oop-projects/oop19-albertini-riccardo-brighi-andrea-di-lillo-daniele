package controller.ballscontroller;

import java.util.function.BiFunction;

public enum Time {
    EFFECTIVE_TIME_SECOND((final Long interval, final Long elapsedTime) -> Double.valueOf(elapsedTime / 1000.0)),
    EFFECTIVE_TIME_MILLISECOND((final Long interval, final Long elapsedTime) -> Double.valueOf(elapsedTime)),
    ABSTRACT_TIME_SECOND((final Long interval, final Long elapsedTime) -> Double.valueOf(interval / 1000.0)),
    ABSTRACT_TIME_MILLISECOND((final Long interval, final Long elapsedTime) -> Double.valueOf(interval));

    private final BiFunction<Long, Long, Double> elapsedTime;

    Time(BiFunction<Long, Long, Double> elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public double getElapsedTime(final long interval, final long elapsedTime) {
        return this.elapsedTime.apply(interval, elapsedTime);
    }
}
