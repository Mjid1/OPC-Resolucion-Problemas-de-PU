package problema6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static problema6.State.*;

class CellTest {

    private RandomizerStub random;
    private Cell cell;

    @BeforeEach
    void setUp() {
        random = new RandomizerStub();
        cell = new Cell(random);
    }

    /** Lleva la celda a TREE y deja el doble como nuevo. */
    private void makeTree() {
        random.growth = true;
        cell.step(false);
        assertEquals(TREE, cell.getState());
        random.reset();
    }

    /** Lleva la celda a BURNING y deja el doble como nuevo. */
    private void makeBurning() {
        makeTree();
        cell.step(true);
        assertEquals(BURNING, cell.getState());
        random.reset();
    }

    @Test
    void newCellIsEmpty() {
        assertEquals(EMPTY, new Cell().getState());
        assertEquals(EMPTY, cell.getState());
    }

    // ---- Regla 4: en una celda vacía brota un árbol con probabilidad PGROWTH ----

    @Test
    void emptyCellStaysEmptyIfNoTreeGrows() {
        cell.step(false);

        assertEquals(EMPTY, cell.getState());
    }

    @Test
    void treeGrowsInEmptyCell() {
        random.growth = true;

        cell.step(false);

        assertEquals(TREE, cell.getState());
    }

    @Test
    void growthIsDecidedWithPGROWTH() {
        cell.step(false);

        assertEquals(List.of(Cell.PGROWTH), random.growthProbabilities);
        assertTrue(random.combustionProbabilities.isEmpty());
    }

    @Test
    void burningNeighbourDoesNotSetFireToAnEmptyCell() {
        cell.step(true);

        assertEquals(EMPTY, cell.getState());
    }

    @Test
    void burningNeighbourDoesNotPreventGrowth() {
        random.growth = true;

        cell.step(true);

        assertEquals(TREE, cell.getState());
    }

    // ---- Regla 2: un árbol arde si tiene un vecino ardiendo ----

    @Test
    void treeWithBurningNeighbourBurns() {
        makeTree();

        cell.step(true);

        assertEquals(BURNING, cell.getState());
    }

    // ---- Regla 3: un árbol arde espontáneamente con probabilidad PBURN ----

    @Test
    void treeWithoutBurningNeighbourStaysTree() {
        makeTree();

        cell.step(false);

        assertEquals(TREE, cell.getState());
    }

    @Test
    void treeBurnsSpontaneously() {
        makeTree();
        random.combustion = true;

        cell.step(false);

        assertEquals(BURNING, cell.getState());
    }

    @Test
    void spontaneousCombustionIsDecidedWithPBURN() {
        makeTree();

        cell.step(false);

        assertEquals(List.of(Cell.PBURN), random.combustionProbabilities);
        assertTrue(random.growthProbabilities.isEmpty());
    }

    @Test
    void treeStaysTreeForManyStepsWithoutFire() {
        makeTree();

        for (int i = 0; i < 100; i++) {
            cell.step(false);
            assertEquals(TREE, cell.getState());
        }
    }

    // ---- Regla 1: una celda ardiendo pasa a vacía ----

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void burningCellBecomesEmpty(boolean hasBurningNeighbour) {
        makeBurning();
        random.growth = true;
        random.combustion = true;

        cell.step(hasBurningNeighbour);

        assertEquals(EMPTY, cell.getState());
    }

    @Test
    void fullCycle() {
        random.growth = true;
        cell.step(false);
        assertEquals(TREE, cell.getState());

        random.growth = false;
        cell.step(false);
        assertEquals(TREE, cell.getState());

        cell.step(true);
        assertEquals(BURNING, cell.getState());

        cell.step(false);
        assertEquals(EMPTY, cell.getState());

        cell.step(false);
        assertEquals(EMPTY, cell.getState());
    }

    @Test
    void cellNeedsARandomizer() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(null));
    }
}
