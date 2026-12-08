package problema4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Prueba la parte común de las tareas compuestas (addSubtask y costInEuros)
 * con una subclase mínima de Composed.
 */
class ComposedTest {

    private Composed composed;

    @BeforeEach
    void setUp() {
        composed = new Composed() {
            @Override
            public int durationInDays() {
                return 0;
            }
        };
    }

    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                () -> "Se esperaba " + expected + " pero era " + actual);
    }

    @Test
    void costWithoutSubtasksIsZero() {
        assertAmount("0", composed.costInEuros());
    }

    @Test
    void costWithOneSubtaskIsItsCost() {
        composed.addSubtask(new TaskStub("300.00", 2));

        assertAmount("300.00", composed.costInEuros());
    }

    @Test
    void costIsTheSumOfTheSubtaskCosts() {
        composed.addSubtask(new TaskStub("100.00", 2));
        composed.addSubtask(new TaskStub("250.50", 5));
        composed.addSubtask(new TaskStub("0.25", 1));

        assertAmount("350.75", composed.costInEuros());
    }

    @Test
    void costIsAskedToTheSubtasksEachTime() {
        TaskStub subtask = new TaskStub("100.00", 2);
        composed.addSubtask(subtask);

        subtask.setCost("180.00");

        assertAmount("180.00", composed.costInEuros());
    }

    @Test
    void composedTasksCanContainComposedTasks() {
        Sequential inner = new Sequential();
        inner.addSubtask(new TaskStub("10.00", 1));
        inner.addSubtask(new TaskStub("20.00", 1));
        composed.addSubtask(inner);
        composed.addSubtask(new TaskStub("5.00", 1));

        assertAmount("35.00", composed.costInEuros());
    }

    @Test
    void nullSubtaskIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> composed.addSubtask(null));
    }

    @Test
    void aTaskCannotBeItsOwnSubtask() {
        assertThrows(IllegalArgumentException.class, () -> composed.addSubtask(composed));
    }
}
