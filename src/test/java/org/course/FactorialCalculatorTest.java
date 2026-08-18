package org.course;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialCalculatorTest {
    FactorialCalculator factorialCalculator = new FactorialCalculator();

    @Test
    void testZeroAndOne(){
        assertEquals(1, factorialCalculator.calculate(0));
        assertEquals(1, factorialCalculator.calculate(1));
    }
    @Test
    void testNormalNumber(){
        assertEquals(24, factorialCalculator.calculate(4));
        assertEquals(120, factorialCalculator. calculate(5));
    }
    @Test
    void testNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            factorialCalculator.calculate(-5);
        });
    }
}

