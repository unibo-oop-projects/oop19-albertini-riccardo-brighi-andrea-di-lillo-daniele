package testutility;

import utility.Counter;
import utility.CounterImpl;
import utility.Observer;
import utility.RangeFactory;
import utility.RangeFactoryImpl;
import utility.Source;
import utility.SourceImpl;

import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestUtility {

    private final RangeFactory factory = new RangeFactoryImpl();

    @Test
    void testRangeIterator() {

        final Iterator<Integer> range = factory.standardRange(2).iterator();

        assertTrue(range.hasNext());
        assertEquals(0, range.next());

        assertTrue(range.hasNext());
        assertEquals(1, range.next());

        assertFalse(range.hasNext());

    }

    @Test
    void testWrongRange() {

        assertThrows(IllegalArgumentException.class, () -> factory.standardRangeFrom(2, 0));

    }

    @Test
    void testCountFrom0() {
        final int limit = 3;
        final Counter counter = new CounterImpl();
        assertEquals(0, counter.getValue());
        for (final int ignored : factory.standardRange(limit)) {
            counter.increment();
        }
        assertEquals(3, counter.getValue());
        counter.reset();
        assertEquals(0, counter.getValue());
    }

    @Test
    void testCountFromN() {
        final int start = 3;
        final int iteration = 3;
        final Counter counter = new CounterImpl(start);
        assertEquals(start, counter.getValue());
        for (final int ignored : factory.standardRange(iteration)) {
            counter.increment();
        }
        assertEquals(start + iteration, counter.getValue());
        counter.reset();
        assertEquals(start, counter.getValue());
    }

    @Test
    void testObserverAndSource() {
        final Source<Integer> s1 = new SourceImpl<>();
        final Source<Integer> s2 = new SourceImpl<>();
        final Integer integer = 2;

        final Observer<Integer> observer = (source, argument) -> {
            assertEquals(s2, source);
            assertEquals(integer, argument);
        };

        s1.addObserver((source, arg) -> {
            assertEquals(s1, source);
            assertEquals(integer, arg);
        });

        s1.notifyObservers(integer);

        s2.addObserver(observer);

        assertEquals(Set.of(observer), s2.getObserversSet());

        s2.removeObserver(observer);

        assertEquals(Set.of(), s2.getObserversSet());
    }
}
