package problema7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static problema7.State.*;

class CellTest {

    private RandomizerStub random;
    private Cell cell;

    @BeforeEach
    void setUp() {
        random = new RandomizerStub();
        cell = new Cell(random);
    }

    /** Infecta al individuo (por contagio de un vecino) y deja el doble como nuevo. */
    private void makeInfected() {
        cell.step(true);
        assertEquals(INFECTED, cell.getState());
        random.reset();
    }

    /** Lleva al individuo a RECOVERED y deja el doble como nuevo. */
    private void makeRecovered() {
        makeInfected();
        for (int day = 0; day < Cell.RECOVERP; day++) {
            cell.step(false);
        }
        assertEquals(RECOVERED, cell.getState());
        random.reset();
    }

    @Test
    void newIndividualIsSusceptible() {
        assertEquals(SUSCEPTIBLE, new Cell().getState());
        assertEquals(SUSCEPTIBLE, cell.getState());
    }

    // ---- Regla 2: infección espontánea con probabilidad PINFECT ----

    @Test
    void susceptibleStaysSusceptibleWithoutInfection() {
        cell.step(false);

        assertEquals(SUSCEPTIBLE, cell.getState());
    }

    @Test
    void susceptibleGetsInfectedSpontaneously() {
        random.infection = true;

        cell.step(false);

        assertEquals(INFECTED, cell.getState());
    }

    @Test
    void spontaneousInfectionIsDecidedWithPINFECT() {
        cell.step(false);

        assertEquals(List.of(Cell.PINFECT), random.probabilities);
    }

    @Test
    void susceptibleStaysSusceptibleForManySteps() {
        for (int i = 0; i < 100; i++) {
            cell.step(false);
            assertEquals(SUSCEPTIBLE, cell.getState());
        }
    }

    // ---- Regla 3: contagio por un vecino infectado ----

    @Test
    void susceptibleWithInfectedNeighbourGetsInfected() {
        random.infection = false;

        cell.step(true);

        assertEquals(INFECTED, cell.getState());
    }

    // ---- Regla 4: tras RECOVERP días pasa a RECOVERED ----

    @Test
    void infectedStaysInfectedUntilTheRecoveryPeriodEnds() {
        makeInfected();

        for (int day = 1; day < Cell.RECOVERP; day++) {
            cell.step(false);
            assertEquals(INFECTED, cell.getState(), "Día " + day + " de infección");
        }
    }

    @Test
    void infectedRecoversAfterRECOVERPDays() {
        makeInfected();

        for (int day = 1; day <= Cell.RECOVERP; day++) {
            cell.step(false);
        }

        assertEquals(RECOVERED, cell.getState());
    }

    @Test
    void infectedNeighboursDoNotDelayTheRecovery() {
        makeInfected();
        random.infection = true;

        for (int day = 1; day <= Cell.RECOVERP; day++) {
            cell.step(true);
        }

        assertEquals(RECOVERED, cell.getState());
    }

    @Test
    void spontaneouslyInfectedAlsoRecoversAfterRECOVERPDays() {
        random.infection = true;
        cell.step(false);
        random.infection = false;

        for (int day = 1; day < Cell.RECOVERP; day++) {
            cell.step(false);
        }
        assertEquals(INFECTED, cell.getState());

        cell.step(false);
        assertEquals(RECOVERED, cell.getState());
    }

    // ---- Regla 5: un recuperado ya no vuelve a infectarse ----

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void recoveredIsImmune(boolean hasInfectedNeighbour) {
        makeRecovered();
        random.infection = true;

        for (int i = 0; i < 50; i++) {
            cell.step(hasInfectedNeighbour);
            assertEquals(RECOVERED, cell.getState());
        }
    }

    @Test
    void cellNeedsARandomizer() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(null));
    }
}
