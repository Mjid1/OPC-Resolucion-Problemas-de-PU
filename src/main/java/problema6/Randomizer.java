package problema6;

/**
 * Decisiones aleatorias que necesita una celda. Cell sólo depende de esta
 * interfaz, así que en las pruebas puede sustituirse por un doble.
 */
public interface Randomizer {

    /** Devuelve true con la probabilidad indicada: el árbol arde espontáneamente. */
    boolean spontaneousCombustion(double probability);

    /** Devuelve true con la probabilidad indicada: brota un árbol en la celda vacía. */
    boolean treeGrowth(double probability);
}
