package problema4;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas con las clases reales combinadas (sin dobles).
 */
class TaskSchedulingIntegrationTest {

    private static Simple simple(String euros, int days) {
        return new Simple(new BigDecimal(euros), days);
    }

    @Test
    void sequentialProjectWithAParallelPhase() {
        Parallel development = new Parallel();
        development.addSubtask(simple("3000", 10));
        development.addSubtask(simple("2000", 15));

        Sequential project = new Sequential();
        project.addSubtask(simple("1000", 5));
        project.addSubtask(development);
        project.addSubtask(simple("500", 2));

        assertEquals(0, new BigDecimal("6500").compareTo(project.costInEuros()));
        assertEquals(22, project.durationInDays());
    }

    @Test
    void parallelProjectWithSequentialBranches() {
        Sequential frontend = new Sequential();
        frontend.addSubtask(simple("800", 3));
        frontend.addSubtask(simple("700", 4));

        Sequential backend = new Sequential();
        backend.addSubtask(simple("1200", 6));
        backend.addSubtask(simple("300", 2));

        Parallel project = new Parallel();
        project.addSubtask(frontend);
        project.addSubtask(backend);

        assertEquals(0, new BigDecimal("3000").compareTo(project.costInEuros()));
        assertEquals(8, project.durationInDays());
    }
}
