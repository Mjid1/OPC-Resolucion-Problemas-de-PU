package problema6;

import java.util.ArrayList;
import java.util.List;

/**
 * Doble de Randomizer: el test decide qué responde cada método y puede
 * consultar con qué probabilidades se ha llamado.
 */
class RandomizerStub implements Randomizer {
    boolean combustion;
    boolean growth;
    final List<Double> combustionProbabilities = new ArrayList<>();
    final List<Double> growthProbabilities = new ArrayList<>();

    @Override
    public boolean spontaneousCombustion(double probability) {
        combustionProbabilities.add(probability);
        return combustion;
    }

    @Override
    public boolean treeGrowth(double probability) {
        growthProbabilities.add(probability);
        return growth;
    }

    void reset() {
        combustion = false;
        growth = false;
        combustionProbabilities.clear();
        growthProbabilities.clear();
    }
}
