package problema7;

public class Cell {
    // Visibles en el paquete para que los tests comprueben qué valores se usan
    static final double PINFECT = 0.00006;
    static final int RECOVERP = 5;

    private final Randomizer randomizer;
    private State state = State.SUSCEPTIBLE;
    private int daysInfected;

    public Cell() {
        this(new JavaRandomizer());
    }

    public Cell(Randomizer randomizer) {
        if (randomizer == null) {
            throw new IllegalArgumentException("El generador aleatorio no puede ser null");
        }
        this.randomizer = randomizer;
    }

    public State getState() {
        return state;
    }

    /**
     * Un individuo infectado en un paso pasa a RECOVERED RECOVERP pasos después.
     */
    public void step(boolean hasInfectedNeighbour) {
        switch (state) {
            case SUSCEPTIBLE -> {
                if (hasInfectedNeighbour || randomizer.spontaneousInfection(PINFECT)) {
                    state = State.INFECTED;
                    daysInfected = 0;
                }
            }
            case INFECTED -> {
                daysInfected++;
                if (daysInfected >= RECOVERP) {
                    state = State.RECOVERED;
                }
            }
            case RECOVERED -> {
                // Inmunizado: ya no cambia de estado
            }
        }
    }
}
