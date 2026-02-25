package model.resources;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuiverTest {
    private Quiver q1;
    private Quiver q2;

    @BeforeEach
    void setUp() {
         q1 = new Quiver(1, 3);
         q2 = new Quiver(2, 0);
    }

    @Test
    void load() {
        q1.load(3);
        assertEquals(6, q1.getCurrent());
    }

    @Test
    void regenerate() {
        q1.regenerate();
        q2.regenerate();

        assertEquals(4, q1.getCurrent());
        assertEquals(2, q2.getCurrent());
    }

    @Test
    void cast() {
        boolean err1 = false;
        try {
            q1.cast();
            q1.cast();
            q1.cast();
        } catch (Exception e) {
            fail("shouldn't get an exception");
            err1 = true;
        }

        assertTrue(!err1);
    }

    @Test
    void canCast() {
        assertTrue(q1.canCast());
        assertFalse(q2.canCast());
    }

    @Test
    void getCurrent() {
        assertEquals(3, q1.getCurrent());
    }
}