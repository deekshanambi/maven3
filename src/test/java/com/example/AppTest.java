package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {
    @Test
    public void testEven() {
        App app = new App();
        assertEquals("Even", app.checkOddEven(10));
    }

    @Test
    public void testOdd() {
        App app = new App();
        assertEquals("Odd", app.checkOddEven(7));
    }
}
