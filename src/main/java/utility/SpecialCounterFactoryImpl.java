package utility;

public class SpecialCounterFactoryImpl implements SpecialCounterFactory {

    public <T extends Number & Comparable<T>> Counter<T> limitCounter(Counter<T> counter, T limit) {
        return this.specialCounter(counter, limit, (source, arg) -> {
        }, false);
    }

    public <T extends Number & Comparable<T>> Counter<T> limitCounterNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver) {
        return this.specialCounter(counter, limit, limitObserver, false);
    }

    public <T extends Number & Comparable<T>> Counter<T> limitCounterResetAndNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver) {
        return this.specialCounter(counter, limit, limitObserver, true);
    }

    private <T extends Number & Comparable<T>> Counter<T> specialCounter(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver, boolean reset) {
        Source<Counter<T>> notify = new SourceImpl<>();
        notify.addObserver(limitObserver);

        return new Counter<>() {

            @Override
            public T getValue() {
                return counter.getValue();
            }

            @Override
            public T getStart() {
                return counter.getStart();
            }

            @Override
            public T getStep() {
                return counter.getStep();
            }

            @Override
            public void increment() {
                if (counter.getValue().compareTo(limit) < 0) {
                    counter.increment();
                    if (counter.getValue().compareTo(limit) >= 0) {
                        notify.notifyObservers(this);
                        if (reset) {
                            this.reset();
                        }
                    }
                }
            }

            @Override
            public void reset() {
                counter.reset();
            }
        };
    }
}
