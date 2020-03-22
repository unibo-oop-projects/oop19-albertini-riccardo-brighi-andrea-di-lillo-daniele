import Utility.*;

import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestUtility {

    RangeFactory factory=new RangeFactoryImpl();

    @Test
    void testRangeIterator(){

        Iterator<Integer> range=factory.standardRange(2).iterator();

        assertTrue(range.hasNext());
        assertEquals(0,range.next());

        assertTrue(range.hasNext());
        assertEquals(1,range.next());

        assertFalse(range.hasNext());

    }

    @Test
    void testWrongRange(){

       assertThrows(IllegalArgumentException.class,()->factory.standardRangeFrom(2,0));

    }

    @Test
    void testCountFrom0(){
        Counter counter=new CounterImpl();
        assertEquals(0,counter.getValue());
        for(int i:factory.standardRange(3)){
            counter.increment();
        }
        assertEquals(3,counter.getValue());
        counter.reset();
        assertEquals(0,counter.getValue());
    }

    @Test
    void testCountFromN(){
        Counter counter=new CounterImpl(3);
        assertEquals(3,counter.getValue());
        for(int i:factory.standardRange(3)){
            counter.increment();
        }
        assertEquals(6,counter.getValue());
        counter.reset();
        assertEquals(3,counter.getValue());
    }
}
