package utility;

import java.util.function.UnaryOperator;

public abstract class CounterFactoryAbstract<T extends Number & Comparable<T>> implements CounterFactory<T> {

    public Counter<T> counterFromValueWithStep(final T startValue, final T step, final UnaryOperator<T> sum) {
        return new Counter<>() {

            private T value = startValue;

            @Override
            public T getValue() {
                return this.value;
            }

            @Override
            public void increment() {
                this.value = sum.apply(this.value);
            }

            @Override
            public void reset() {
                this.value = startValue;
            }
        };
    }
}
