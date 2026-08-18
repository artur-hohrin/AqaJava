package org.course;

import org.testng.annotations.Test;
import org.testng.Assert;

public class FactorialCalculatorTest {
    FactorialCalculator factorialCalculator = new FactorialCalculator();

    @Test
    void testZeroAndOne(){
        Assert.assertEquals(1, factorialCalculator.calculate(0));
        Assert.assertEquals(1, factorialCalculator.calculate(1));
    }
    @Test
    void testNormalNumber(){
        Assert.assertEquals(24, factorialCalculator.calculate(4));
        Assert.assertEquals(120, factorialCalculator. calculate(5));
    }
    @Test
    void testNegativeNumberThrowsException() {
        Assert.assertThrows(IllegalArgumentException.class, () -> {
            factorialCalculator.calculate(-5);
        });
    }
}

