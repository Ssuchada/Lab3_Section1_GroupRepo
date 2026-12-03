
import org.junit.jupiter.api.Test;

import fizzbuzz.FizzBuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    void testNumberOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }
}
