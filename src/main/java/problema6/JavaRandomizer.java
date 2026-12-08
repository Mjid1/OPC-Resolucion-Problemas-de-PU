package problema6;

import java.util.Random;

/**
 * Implementación real de Randomizer basada en java.util.Random.
 */
public class JavaRandomizer implements Randomizer {
    private final Random random;

    public JavaRandomizer() {
        this(new Random());
    }

    public JavaRandomizer(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("Random no puede ser null");
        }
        this.random = random;
    }

    @Override
    public boolean spontaneousCombustion(double probability) {
        return happens(probability);
    }

    @Override
    public boolean treeGrowth(double probability) {
        return happens(probability);
    }

    private boolean happens(double probability) {
        return random.nextDouble() < probability;
    }
}
