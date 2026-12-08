package problema3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    private static BigDecimal euros(String amount) {
        return new BigDecimal(amount);
    }

    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, euros(expected).compareTo(actual),
                () -> "Se esperaba " + expected + " pero era " + actual);
    }

    // ---- getTotal y addLine ----

    @Test
    void newReceiptHasZeroTotal() {
        assertAmount("0", receipt.getTotal());
    }

    @Test
    void oneLineTotalIsPriceTimesUnits() throws IsClosedException {
        receipt.addLine(euros("2.50"), 4);

        assertAmount("10.00", receipt.getTotal());
    }

    @Test
    void totalAddsUpAllLines() throws IsClosedException {
        receipt.addLine(euros("2.50"), 4);
        receipt.addLine(euros("0.99"), 1);
        receipt.addLine(euros("10"), 2);

        assertAmount("30.99", receipt.getTotal());
    }

    @Test
    void freeProductDoesNotChangeTotal() throws IsClosedException {
        receipt.addLine(euros("3.00"), 1);
        receipt.addLine(euros("0"), 5);

        assertAmount("3.00", receipt.getTotal());
    }

    @Test
    void totalCanBeAskedAtAnyMoment() throws IsClosedException {
        assertAmount("0", receipt.getTotal());
        receipt.addLine(euros("1.25"), 2);
        assertAmount("2.50", receipt.getTotal());
        receipt.addLine(euros("3.00"), 1);
        assertAmount("5.50", receipt.getTotal());
        receipt.addTaxes(euros("10"));
        assertAmount("6.05", receipt.getTotal());
        assertAmount("6.05", receipt.getTotal());
    }

    // ---- addTaxes ----

    @Test
    void addTaxesAddsThePercentageToTheTotal() throws IsClosedException {
        receipt.addLine(euros("100.00"), 1);

        receipt.addTaxes(euros("21"));

        assertAmount("121.00", receipt.getTotal());
    }

    @Test
    void addTaxesWithDecimalPercentage() throws IsClosedException {
        receipt.addLine(euros("50.00"), 4);

        receipt.addTaxes(euros("4.5"));

        assertAmount("209.00", receipt.getTotal());
    }

    @Test
    void taxesAreRoundedToCents() throws IsClosedException {
        receipt.addLine(euros("10.01"), 1); // 21% = 2.1021 -> 2.10

        receipt.addTaxes(euros("21"));

        assertAmount("12.11", receipt.getTotal());
    }

    @Test
    void taxesAreRoundedHalfUp() throws IsClosedException {
        receipt.addLine(euros("0.50"), 1); // 21% = 0.105 -> 0.11

        receipt.addTaxes(euros("21"));

        assertAmount("0.61", receipt.getTotal());
    }

    @Test
    void zeroPercentTaxesKeepTheTotal() throws IsClosedException {
        receipt.addLine(euros("8.40"), 3);

        receipt.addTaxes(euros("0"));

        assertAmount("25.20", receipt.getTotal());
    }

    @Test
    void taxesOnEmptyReceiptAreZero() throws IsClosedException {
        receipt.addTaxes(euros("21"));

        assertAmount("0", receipt.getTotal());
    }

    // ---- Recibo cerrado: IsClosedException ----

    @Test
    void addLineOnClosedReceiptThrows() throws IsClosedException {
        receipt.addLine(euros("10.00"), 1);
        receipt.addTaxes(euros("10"));

        assertThrows(IsClosedException.class, () -> receipt.addLine(euros("5.00"), 1));
        assertAmount("11.00", receipt.getTotal());
    }

    @Test
    void addTaxesTwiceThrows() throws IsClosedException {
        receipt.addLine(euros("10.00"), 1);
        receipt.addTaxes(euros("10"));

        assertThrows(IsClosedException.class, () -> receipt.addTaxes(euros("10")));
        assertAmount("11.00", receipt.getTotal());
    }

    @Test
    void emptyReceiptIsAlsoClosedByAddTaxes() throws IsClosedException {
        receipt.addTaxes(euros("21"));

        assertThrows(IsClosedException.class, () -> receipt.addLine(euros("1.00"), 1));
    }

    @Test
    void closedReceiptIsCheckedBeforeTheArguments() throws IsClosedException {
        receipt.addTaxes(euros("21"));

        assertThrows(IsClosedException.class, () -> receipt.addLine(null, -1));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(null));
    }

    // ---- Argumentos inválidos ----

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void nonPositiveUnitsAreRejected(int numUnits) {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(euros("1.00"), numUnits));
        assertAmount("0", receipt.getTotal());
    }

    @Test
    void nullPriceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(null, 1));
    }

    @Test
    void negativePriceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(euros("-0.01"), 1));
    }

    @Test
    void invalidPercentageIsRejectedAndReceiptStaysOpen() throws IsClosedException {
        assertThrows(IllegalArgumentException.class, () -> receipt.addTaxes(null));
        assertThrows(IllegalArgumentException.class, () -> receipt.addTaxes(euros("-1")));

        receipt.addLine(euros("2.00"), 1);
        assertAmount("2.00", receipt.getTotal());
    }
}
