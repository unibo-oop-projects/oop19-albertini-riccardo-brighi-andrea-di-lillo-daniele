package utility;

public class CounterFactoryInteger implements CounterFactory<Integer> {

    @Override
    public final Counter<Integer> standardCounter() {
        final int start = 0;
        return this.standardCounterFromValue(start);
    }

    @Override
    public final Counter<Integer> standardCounterFromValue(final Integer startValue) {
        final int step = 1;
        return this.counterFromValueWithStep(startValue, step);
    }

    @Override
    public final Counter<Integer> counterWithStep(final Integer step) {
        final int start = 0;
        return this.counterFromValueWithStep(start, step);
    }

    @Override
    public final Counter<Integer> counterFromValueWithStep(final Integer startValue, final Integer step) {
        return new Counter<>() {

            private int value = startValue;

            @Override
            public Integer getValue() {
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
