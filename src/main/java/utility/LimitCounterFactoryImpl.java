package utility;

public class LimitCounterFactoryImpl implements LimitCounterFactory {

    /**
     * @param counter the counter to use
     * @param limit   the limit of the counter
     * @param <T>     the type of the counter
     * @return a counter that is limited to @param limit
     */
    public <T extends Number & Comparable<T>> Counter<T> limitCounter(final Counter<T> counter, final T limit) {
        return this.limitCounterGeneric(counter, limit, (source, arg) -> {
        }, false);
    }

    /**
     * @param counter       the counter to use
     * @param limit         the limit of the counter
     * @param limitObserver the listener of the reach limit
     * @param <T>           the type of the counter
     * @return a counter that is limited to @param limit and notify when the @param limit is reach
     */
    public <T extends Number & Comparable<T>> Counter<T> limitCounterNotify(final Counter<T> counter, final T limit, final Observer<Counter<T>> limitObserver) {
        return this.limitCounterGeneric(counter, limit, limitObserver, false);
    }

    /**
     * @param counter       the counter to use
     * @param limit         the limit of the counter
     * @param limitObserver the listener of the reach limit
     * @param <T>           type of the counter
     * @return a counter that is limited to @param limit, notify when the @param limit is reach and reset
     */
    public <T extends Number & Comparable<T>> Counter<T> limitCounterResetAndNotify(final Counter<T> counter, final T limit, final Observer<Counter<T>> limitObserver) {
        return this.limitCounterGeneric(counter, limit, limitObserver, true);
    }

    private <T extends Number & Comparable<T>> Counter<T> limitCounterGeneric(final Counter<T> counter, final T limit, final Observer<Counter<T>> limitObserver, final boolean reset) {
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
