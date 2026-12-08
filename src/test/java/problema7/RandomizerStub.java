package problema7;

import java.util.ArrayList;
import java.util.List;

/**
 * Doble de Randomizer: el test decide la respuesta y puede consultar con qué
 * probabilidades se ha llamado.
 */
class RandomizerStub implements Randomizer {
    boolean infection;
    final List<Double> probabilities = new ArrayList<>();

    @Override
    public boolean spontaneousInfection(double probability) {
        probabilities.add(probability);
        return infection;
    }

    void reset() {
        infection = false;
        probabilities.clear();
    }
}
