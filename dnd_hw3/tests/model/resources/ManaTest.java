package model.resources;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManaTest {
    private Mana mana1;
    private Mana mana3;
    private Mana mana2;

    private final int MAX = 200;

    @BeforeEach
    void setUp() {
        mana1 = new Mana(MAX, 20, 10, MAX / 2);
        mana2 = new Mana(MAX, 30, MAX, MAX / 4);
        mana3 = new Mana(MAX, 50, 30, 0);
    }

    @Test
    void load() {
        mana1.load(3);
        assertEquals(103, mana1.getCurrent());
    }

    @Test
    void increaseMax() {
        mana1.increaseMax(5);
        assertEquals(MAX + 5, mana1.getMax());
        assertEquals(100, mana1.getCurrent());
    }

    @Test
    void regenerate() {
        mana1.regenerate();
        mana2.regenerate();
        mana3.regenerate();

        assertEquals(110, mana1.getCurrent());
        assertEquals(MAX, mana2.getCurrent());
        assertEquals(30, mana3.getCurrent());
    }

    @Test
    void fill() {
        mana1.fill();
        assertEquals(MAX, mana1.getCurrent());
    }

    @Test
    void cast() {
        boolean err1 = false;
        try {
            mana2.cast();
        } catch (Exception e) {
            fail("shouldn't get an exception");
            err1 = true;
        }

        assertTrue(!err1);
    }

    @Test
    void canCast() {
        assertTrue(mana1.canCast());
        assertTrue(mana2.canCast());
        assertFalse(mana3.canCast());
    }

    @Test
    void getCurrent() {
        assertEquals(100, mana1.getCurrent());
    }
}