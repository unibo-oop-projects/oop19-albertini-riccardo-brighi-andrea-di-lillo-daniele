package utility;

public interface Counter<T extends Number> {

    /**
     * @return the actual value of the counter
     */
    T getValue();

    /**
     * increment of one unit the counter.
     */

    void increment();

    /**
     * reset the counter to the start value.
     */

    void reset();

}
