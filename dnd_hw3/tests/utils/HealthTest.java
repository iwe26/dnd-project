package utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HealthTest {
    private Health health1;
    private Health health2;
    private Health health3;
    private static final int HEALTH = 100;
    private static final double ERROR = 0.001;

    @BeforeEach
    void setUp() {
        health1 = new Health(HEALTH);
        health2 = new Health(HEALTH);
        health3 = new Health(HEALTH);
    }

    @Test
    void takeDamage() {
        int damage1 = 20, damage2 = HEALTH + 10;
        health1.takeDamage(damage1);
        health2.takeDamage(damage2);
        assertEquals(HEALTH - damage1, health1.getCurrent(), ERROR, "current health should be " + (HEALTH - damage1));
        assertEquals(0, health2.getCurrent(), ERROR, "current health should be 0");
    }

    @Test
    void increaseMax() {
        health1.increaseMax(HEALTH);
        assertEquals(HEALTH * 2, health1.getCapacity(), ERROR, "health capacity should be " + HEALTH * 2);
        assertEquals(HEALTH, health1.getCurrent(), ERROR, "current health should be " + HEALTH);
    }

    @Test
    void heal() {
        health1.takeDamage(HEALTH / 2);
        health2.takeDamage(HEALTH / 2);
        health3.takeDamage(HEALTH / 2);

        health1.heal();
        health2.heal(HEALTH / 4);
        health3.heal(HEALTH);

        assertEquals(HEALTH, health1.getCurrent(), ERROR, "current health should be " + HEALTH);
        assertEquals(HEALTH * 3 / 4, health2.getCurrent(), ERROR, "current health should be " + HEALTH * 3 / 4);
        assertEquals(HEALTH, health3.getCurrent(), ERROR, "current health should be " + HEALTH);
    }
}