package utility;

public class CounterImpl implements Counter {

    private final int start;
    private int value;

    /**
     * create a counter that start from 0.
     */
    public CounterImpl() {
        this(0);
    }

    /**
     * @param start the number to start counting
     *              <p>
     *              create a counter that start from @param start.
     *              </p>
     */

    public CounterImpl(final int start) {
        this.start = start;
        this.reset();
    }

    @Override
    public final int getValue() {
        return this.value;
    }

    @Override
    public final void increment() {
        this.value++;
    }

    @Override
    public final void reset() {
        this.value = this.start;
    }

}

