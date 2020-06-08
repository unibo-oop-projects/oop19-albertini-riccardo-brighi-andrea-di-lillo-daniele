package utility;

import java.util.function.BinaryOperator;

public abstract class CounterFactoryAbstract<T extends Number & Comparable<T>> implements CounterFactory<T> {

    public Counter<T> counterFromValueWithStep(final T startValue, final T step, final BinaryOperator<T> sum) {
        return new Counter<>() {

            private T value = startValue;

            @Override
            public T getValue() {
                return this.value;
            }

            @Override
            public T getStep() {
                return step;
            }

            @Override
            public T getStart() {
                return startValue;
            }

            @Override
            public void increment() {
                this.value = sum.apply(value, step);
            }

            @Override
            public void reset() {
                this.value = startValue;
            }
        };
    }
}
