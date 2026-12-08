package problema4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ParallelTest {

    private Parallel parallel;

    @BeforeEach
    void setUp() {
        parallel = new Parallel();
    }

    @Test
    void durationWithoutSubtasksIsZero() {
        assertEquals(0, parallel.durationInDays());
    }

    @Test
    void durationWithOneSubtaskIsItsDuration() {
        parallel.addSubtask(new TaskStub("10", 4));

        assertEquals(4, parallel.durationInDays());
    }

    @Test
    void durationIsTheMaximumWhenItIsFirst() {
        parallel.addSubtask(new TaskStub("10", 9));
        parallel.addSubtask(new TaskStub("10", 3));
        parallel.addSubtask(new TaskStub("10", 5));

        assertEquals(9, parallel.durationInDays());
    }

    @Test
    void durationIsTheMaximumWhenItIsInTheMiddle() {
        parallel.addSubtask(new TaskStub("10", 3));
        parallel.addSubtask(new TaskStub("10", 9));
        parallel.addSubtask(new TaskStub("10", 5));

        assertEquals(9, parallel.durationInDays());
    }

    @Test
    void durationIsTheMaximumWhenItIsLast() {
        parallel.addSubtask(new TaskStub("10", 3));
        parallel.addSubtask(new TaskStub("10", 5));
        parallel.addSubtask(new TaskStub("10", 9));

        assertEquals(9, parallel.durationInDays());
    }

    @Test
    void subtasksWithTheSameDuration() {
        parallel.addSubtask(new TaskStub("10", 6));
        parallel.addSubtask(new TaskStub("10", 6));

        assertEquals(6, parallel.durationInDays());
    }

    @Test
    void subtasksOfZeroDays() {
        parallel.addSubtask(new TaskStub("10", 0));
        parallel.addSubtask(new TaskStub("10", 0));

        assertEquals(0, parallel.durationInDays());
    }

    @Test
    void durationIsAskedToTheSubtasksEachTime() {
        TaskStub subtask = new TaskStub("10", 2);
        parallel.addSubtask(subtask);
        parallel.addSubtask(new TaskStub("10", 5));

        subtask.setDays(8);

        assertEquals(8, parallel.durationInDays());
    }

    @Test
    void costIsTheSumOfTheSubtaskCosts() {
        parallel.addSubtask(new TaskStub("10.50", 4));
        parallel.addSubtask(new TaskStub("20.00", 6));

        assertEquals(0, new BigDecimal("30.50").compareTo(parallel.costInEuros()));
    }
}
