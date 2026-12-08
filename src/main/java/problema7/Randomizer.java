package problema7;

/**
 * Decisiones aleatorias que necesita una celda. Cell sólo depende de esta
 * interfaz, así que en las pruebas puede sustituirse por un doble.
 */
public interface Randomizer {

    /** Devuelve true con la probabilidad indicada: el individuo se infecta espontáneamente. */
    boolean spontaneousInfection(double probability);
}
