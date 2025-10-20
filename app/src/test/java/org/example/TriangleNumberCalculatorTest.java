
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleNumberCalculatorTest {
    @Test
    public void testValueBaseCases() {
        TriangleNumberCalculator app = new TriangleNumberCalculator();
        assertEquals(0, app.value(0));
        assertEquals(1, app.value(1));
        assertEquals(3, app.value(2));
        assertEquals(6, app.value(3));
        assertEquals(10, app.value(4));
    }

    @Test
    public void testValueRecursive() {
        TriangleNumberCalculator app = new TriangleNumberCalculator();
        assertEquals(6, app.value(2));
        assertEquals(10, app.value(1));
        assertEquals(0, app.value(0));
    }

    @Test
    public void testAdd() {
        TriangleNumberCalculator app = new TriangleNumberCalculator();
        assertEquals(10, app.add(2, 2));
        assertEquals(6, app.add(1, 2));
        assertEquals(0, app.add(0, 0));
    }

    @Test
    public void testSubtract() {
        TriangleNumberCalculator app = new TriangleNumberCalculator();
        assertEquals(0, app.subtract(2, 2));
        assertEquals(3, app.subtract(2, 1));
        assertEquals(0, app.subtract(1, 1));
    }

    @Test
    public void testLargeInput() {
        TriangleNumberCalculator app = new TriangleNumberCalculator();
        assertEquals(55, app.value(10));
    }
}