package problema6;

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

    private static JavaRandomizer randomizerReturning(double value) {
        return new JavaRandomizer(new FixedRandom(value));
    }

    @Test
    void eventHappensWhenTheRandomValueIsBelowTheProbability() {
        assertTrue(randomizerReturning(0.0).treeGrowth(0.01));
        assertTrue(randomizerReturning(0.009).treeGrowth(0.01));
        assertTrue(randomizerReturning(0.00005).spontaneousCombustion(0.00006));
    }

    @Test
    void eventDoesNotHappenWhenTheRandomValueEqualsTheProbability() {
        assertFalse(randomizerReturning(0.01).treeGrowth(0.01));
        assertFalse(randomizerReturning(0.00006).spontaneousCombustion(0.00006));
    }

    @Test
    void eventDoesNotHappenWhenTheRandomValueIsAboveTheProbability() {
        assertFalse(randomizerReturning(0.5).treeGrowth(0.01));
        assertFalse(randomizerReturning(0.99).spontaneousCombustion(0.00006));
    }

    @Test
    void probabilityZeroNeverHappensAndOneAlwaysHappens() {
        assertFalse(randomizerReturning(0.0).treeGrowth(0.0));
        assertTrue(randomizerReturning(0.999999).treeGrowth(1.0));
    }

    @Test
    void randomCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> new JavaRandomizer(null));
    }
}
