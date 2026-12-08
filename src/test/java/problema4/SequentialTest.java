package problema4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SequentialTest {

    private Sequential sequential;

    @BeforeEach
    void setUp() {
        sequential = new Sequential();
    }

    @Test
    void durationWithoutSubtasksIsZero() {
        assertEquals(0, sequential.durationInDays());
    }

    @Test
    void durationWithOneSubtaskIsItsDuration() {
        sequential.addSubtask(new TaskStub("10", 4));

        assertEquals(4, sequential.durationInDays());
    }

    @Test
    void durationIsTheSumOfTheSubtaskDurations() {
        sequential.addSubtask(new TaskStub("10", 4));
        sequential.addSubtask(new TaskStub("10", 0));
        sequential.addSubtask(new TaskStub("10", 6));

        assertEquals(10, sequential.durationInDays());
    }

    @Test
    void durationIsAskedToTheSubtasksEachTime() {
        TaskStub subtask = new TaskStub("10", 4);
        sequential.addSubtask(subtask);
        sequential.addSubtask(new TaskStub("10", 1));

        subtask.setDays(9);

        assertEquals(10, sequential.durationInDays());
    }

    @Test
    void costIsTheSumOfTheSubtaskCosts() {
        sequential.addSubtask(new TaskStub("10.50", 4));
        sequential.addSubtask(new TaskStub("20.00", 6));

        assertEquals(0, new BigDecimal("30.50").compareTo(sequential.costInEuros()));
    }
}
