package model.resources;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CooldownTest {
    private Cooldown cd1;
    private Cooldown cd2;
    private Cooldown cd3;

    @BeforeEach
    void setUp() {
        cd1 = new Cooldown(3);
        cd2 = new Cooldown(5);
        cd3 = new Cooldown(3);
        try {
            cd3.cast();
        } catch (Exception e) { }
    }

    @Test
    void regenerate() {
        cd3.regenerate();
        cd3.regenerate();
        assertEquals(1, cd3.getCurrent());
    }

    @Test
    void fill() {
        cd3.fill();
        assertEquals(0, cd3.getCurrent());
    }

    @Test
    void cast() {
        boolean err1 = false, err2 = false;
        try {
            cd1.cast();
        } catch (Exception e) {
            fail("shouldn't get an exception");
            err1 = true;
        }

        try {
            cd3.cast();
            fail("should get an exception");
        } catch (Exception e) {
            err2 = true;
        }

        assertTrue(!err1 && err2);
    }

    @Test
    void canCast() {
        assertTrue(cd1.canCast());
        assertTrue(cd2.canCast());
        assertFalse(cd3.canCast());
    }

    @Test
    void getCurrent() {
        try {
            cd1.cast();
        } catch (Exception e) {
            fail("shouldn't get an exception");
        }

        assertEquals(3, cd3.getCurrent());
        assertEquals(0 ,cd2.getCurrent());
    }
}