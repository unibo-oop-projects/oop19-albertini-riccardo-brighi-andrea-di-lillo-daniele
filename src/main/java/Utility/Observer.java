package Utility;

@FunctionalInterface
public interface Observer<T> {

    /**
     *
     * @param s the source of the call
     * @param arg the new object
     */
     void update(Source<? extends T> s, T arg);
}
