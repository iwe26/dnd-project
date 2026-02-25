package utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {
    private Position p1;
    private Position p2;
    private static final double ERROR = 0.001;

    @BeforeEach
    void setUp() {
        p1 = new Position(5, 5);
        p2 = new Position(8, 9);
    }

    @Test
    void range() {
        assertEquals(5, p1.range(p2), ERROR, "range should be 5");
    }

    @Test
    void add() {
        p1.add(p2);
        assertEquals(13, p1.getX(), ERROR, "p1.x should be 13");
        assertEquals(14, p1.getY(), ERROR, "p1.y should be 14");
        assertEquals(8, p2.getX(), ERROR, "p2.x should be 8");
        assertEquals(9, p2.getY(), ERROR, "p2.y should be 9");
    }

    @Test
    void left() {
        Position left = p1.left();
        assertEquals(0, left.compareTo(new Position(4, 5)), ERROR, "left should be (4, 5)");
    }

    @Test
    void right() {
        Position right = p1.right();
        assertEquals(0, right.compareTo(new Position(6, 5)), ERROR, "right should be (6, 5)");
    }

    @Test
    void down() {
        Position down = p1.down();
        assertEquals(0, down.compareTo(new Position(5, 6)), ERROR, "down should be (5, 6)");
    }

    @Test
    void up() {
        Position up = p1.up();
        assertEquals(0, up.compareTo(new Position(5, 4)), ERROR, "up should be (5, 4)");
    }

    @Test
    void compareTo() {
        assertTrue(p1.compareTo(p2) < 0, "p1 should be less than p2");
        assertTrue(p2.compareTo(p1) > 0, "p2 should be greater than p1");
        assertTrue(p2.left().compareTo(p2.left()) == 0, "should be equal");
    }
}