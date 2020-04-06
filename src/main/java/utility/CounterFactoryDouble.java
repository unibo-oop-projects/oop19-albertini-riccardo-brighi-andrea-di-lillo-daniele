package utility;

public class CounterFactoryDouble implements CounterFactory<Double> {
    @Override
    public final Counter<Double> standardCounter() {
        final double start = 0.0;
        return this.standardCounterFromValue(start);
    }

    @Override
    public final Counter<Double> standardCounterFromValue(final Double startValue) {
        final double step = 0.1;
        return this.counterFromValueWithStep(startValue, step);
    }

    @Override
    public final Counter<Double> counterWithStep(final Double step) {
        final double start = 0.0;
        return this.counterFromValueWithStep(start, step);
    }

    @Override
    public final Counter<Double> counterFromValueWithStep(final Double startValue, final Double step) {
        return new Counter<>() {

            private double value = startValue;

            @Override
            public Double getValue() {
                return this.value;
            }

            @Override
            public void increment() {
                this.value = this.value + step;
            }

            @Override
            public void reset() {
                this.value = startValue;
            }
        };
    }
}
