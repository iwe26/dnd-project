package model.resources;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnergyTest {
    private Energy e1;
    private Energy e2;
    private Energy e3;
    private final int MAX = 100;

    @BeforeEach
    void setUp() {
        e1 = new Energy(MAX, 10, 20);
        e2 = new Energy(MAX, 20, 10);
        e3 = new Energy(MAX, 30, 60);
        try {
            e2.cast();
        } catch (Exception e) { }

        try {
            e3.cast();
        } catch (Exception e) { }
    }

    @Test
    void regenerate() {
        e2.regenerate();
        e3.regenerate();

        assertEquals(90, e2.getCurrent());
        assertEquals(MAX, e3.getCurrent());
    }

    @Test
    void fill() {
        e2.fill();
        e3.fill();
        assertEquals(MAX, e2.getCurrent());
        assertEquals(MAX, e3.getCurrent());
    }

    @Test
    void cast() {
        boolean err1 = false;
        try {
            e1.cast();
        } catch (Exception e) {
            fail("shouldn't get an exception");
            err1 = true;
        }

        assertTrue(!err1);
    }

    @Test
    void canCast() {
        assertTrue(e1.canCast());
        assertTrue(e2.canCast());
    }

    @Test
    void getCurrent() {
        assertEquals(MAX, e1.getCurrent());
        assertEquals(MAX - 20, e2.getCurrent());
        assertEquals(MAX - 30, e3.getCurrent());
    }
}