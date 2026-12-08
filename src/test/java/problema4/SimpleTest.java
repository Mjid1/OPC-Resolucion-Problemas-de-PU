package problema4;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SimpleTest {

    @Test
    void costAndDurationAreTheOnesGivenInTheConstructor() {
        Simple task = new Simple(new BigDecimal("1250.50"), 7);

        assertEquals(0, new BigDecimal("1250.50").compareTo(task.costInEuros()));
        assertEquals(7, task.durationInDays());
    }

    @Test
    void zeroCostAndZeroDurationAreAllowed() {
        Simple task = new Simple(BigDecimal.ZERO, 0);

        assertEquals(0, BigDecimal.ZERO.compareTo(task.costInEuros()));
        assertEquals(0, task.durationInDays());
    }

    @Test
    void nullCostIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Simple(null, 1));
    }

    @Test
    void negativeCostIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Simple(new BigDecimal("-1"), 1));
    }

    @Test
    void negativeDurationIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Simple(BigDecimal.TEN, -1));
    }
}
