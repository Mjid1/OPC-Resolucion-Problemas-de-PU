package problema6;

public class Cell {
    // Visibles en el paquete para que los tests comprueben qué probabilidad se usa
    static final double PBURN = 0.00006;
    static final double PGROWTH = 0.01;

    private final Randomizer randomizer;
    private State state = State.EMPTY;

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

    public void step(boolean hasBurningNeighbour) {
        switch (state) {
            case BURNING -> state = State.EMPTY;
            case TREE -> {
                if (hasBurningNeighbour || randomizer.spontaneousCombustion(PBURN)) {
                    state = State.BURNING;
                }
            }
            case EMPTY -> {
                if (randomizer.treeGrowth(PGROWTH)) {
                    state = State.TREE;
                }
            }
        }
    }
}
