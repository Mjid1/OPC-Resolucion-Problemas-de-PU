package problema7;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Prueba la implementación real sustituyendo java.util.Random por una clase
 * que siempre devuelve el mismo valor.
 */
class JavaRandomizerTest {

    private static class FixedRandom extends Random {
        private final double value;

        FixedRandom(double value) {
            this.value = value;
        }

        @Override
        public double nextDouble() {
            return value;
        }
    }

    private static boolean infects(double randomValue, double probability) {
        return new JavaRandomizer(new FixedRandom(randomValue)).spontaneousInfection(probability);
    }

    @Test
    void infectionHappensWhenTheRandomValueIsBelowTheProbability() {
        assertTrue(infects(0.0, 0.00006));
        assertTrue(infects(0.00005, 0.00006));
    }

    @Test
    void infectionDoesNotHappenAtOrAboveTheProbability() {
        assertFalse(infects(0.00006, 0.00006));
        assertFalse(infects(0.7, 0.00006));
    }

    @Test
    void randomCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new JavaRandomizer(null));
    }
}
