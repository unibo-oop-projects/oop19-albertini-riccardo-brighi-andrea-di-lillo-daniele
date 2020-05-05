package utility;

public interface SpecialCounterFactory {

    /**
     *
     * @param counter the counter to use
     * @param limit the limit of the counter
     * @param <T> the type of the counter
     * @return a Counter that is limited
     */
    <T extends Number & Comparable<T>> Counter<T> limitCounter(Counter<T> counter, T limit);

    /**
     *
     * @param counter the counter to use
     * @param limit the limit of the counter
     * @param limitObserver the listener of the reach limit
     * @param <T> the type of the counter
     * @return a Counter that is limited and that notify when is reach
     */
    <T extends Number & Comparable<T>> Counter<T> limitCounterNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver);

    /**
     *
     * @param counter the counter to use
     * @param limit the limit of the counter
     * @param limitObserver the listener of the reach limit
     * @param <T> the type of the counter
     * @return a Counter that is limited and that notify when is reach and then reset
     */
    <T extends Number & Comparable<T>> Counter<T> limitCounterResetAndNotify(Counter<T> counter, T limit, Observer<Counter<T>> limitObserver);
}