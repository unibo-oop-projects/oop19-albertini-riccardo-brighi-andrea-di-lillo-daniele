package utility;

public class LimitCounterFactoryImpl implements LimitCounterFactory {

    public <T extends Number & Comparable<T>> Counter<T> limitCounter(Counter<T> counter, T limit) {
        return this.limitCounterGeneric(counter, limit, (source, arg) -> {
        }, false);
    }

    public <T extends Number & Comparable<T>> Counter<T> limitCounterNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver) {
        return this.limitCounterGeneric(counter, limit, limitObserver, false);
    }

    public <T extends Number & Comparable<T>> Counter<T> limitCounterResetAndNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver) {
        return this.limitCounterGeneric(counter, limit, limitObserver, true);
    }

    private <T extends Number & Comparable<T>> Counter<T> limitCounterGeneric(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver, boolean reset) {
        Source<Counter<T>> notify = new SourceImpl<>();
        notify.addObserver(limitObserver);
        final int initial = limit.compareTo(counter.getStart());
        if (initial == -limit.compareTo(counter.getValue())
                || initial != Math.signum(counter.getStep().doubleValue())) {
            throw new IllegalArgumentException();
        }

        return new Counter<>() {
            @Override
            public T getValue() {
                return counter.getValue().compareTo(limit) < 0 ? counter.getValue() : limit;
            }

            @Override
            public T getStep() {
                return counter.getStep();
            }

            @Override
            public T getStart() {
                return counter.getStart();
            }

            @Override
            public void increment() {
                if (limit.compareTo(counter.getValue()) == initial) {
                    counter.increment();
                    if (limit.compareTo(counter.getValue()) == -initial) {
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
