package problema5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    private ProductsDBStub productsDB;
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        productsDB = new ProductsDBStub();
        productsDB.addProduct("LECHE", "1.50");
        productsDB.addProduct("PAN", "0.80");
        productsDB.addProduct("ACEITE", "8.95");
        receipt = new Receipt(productsDB);
    }

    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                () -> "Se esperaba " + expected + " pero era " + actual);
    }

    // ---- addLine con precios de la base de datos ----

    @Test
    void newReceiptHasZeroTotal() {
        assertAmount("0", receipt.getTotal());
    }

    @Test
    void lineUsesThePriceFromTheDatabase() throws Exception {
        receipt.addLine("LECHE", 2);

        assertAmount("3.00", receipt.getTotal());
        assertEquals(List.of("LECHE"), productsDB.getQueriedIDs());
    }

    @Test
    void totalAddsUpAllLines() throws Exception {
        receipt.addLine("LECHE", 2);   // 3.00
        receipt.addLine("PAN", 3);     // 2.40
        receipt.addLine("ACEITE", 1);  // 8.95

        assertAmount("14.35", receipt.getTotal());
        assertEquals(List.of("LECHE", "PAN", "ACEITE"), productsDB.getQueriedIDs());
    }

    @Test
    void sameProductInSeveralLines() throws Exception {
        receipt.addLine("PAN", 1);
        receipt.addLine("PAN", 2);

        assertAmount("2.40", receipt.getTotal());
    }

    // ---- Producto inexistente: DoesNotExistException ----

    @Test
    void unknownProductThrowsDoesNotExist() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("CAVIAR", 1));
        assertEquals(List.of("CAVIAR"), productsDB.getQueriedIDs());
    }

    @Test
    void unknownProductDoesNotChangeTheReceipt() throws Exception {
        receipt.addLine("LECHE", 1);

        assertThrows(DoesNotExistException.class, () -> receipt.addLine("CAVIAR", 1));

        assertAmount("1.50", receipt.getTotal());
        receipt.addLine("PAN", 1);
        assertAmount("2.30", receipt.getTotal());
    }

    // ---- addTaxes ----

    @Test
    void addTaxesAddsThePercentageToTheTotal() throws Exception {
        receipt.addLine("ACEITE", 2); // 17.90

        receipt.addTaxes(new BigDecimal("10"));

        assertAmount("19.69", receipt.getTotal());
    }

    @Test
    void taxesAreRoundedToCents() throws Exception {
        receipt.addLine("LECHE", 2);  // 3.00
        receipt.addLine("PAN", 3);    // 2.40 -> 5.40; 21% = 1.134 -> 1.13

        receipt.addTaxes(new BigDecimal("21"));

        assertAmount("6.53", receipt.getTotal());
    }

    // ---- Recibo cerrado: IsClosedException ----

    @Test
    void addLineOnClosedReceiptThrowsAndDoesNotQueryTheDatabase() throws Exception {
        receipt.addLine("LECHE", 1);
        receipt.addTaxes(new BigDecimal("10"));

        assertThrows(IsClosedException.class, () -> receipt.addLine("PAN", 1));

        assertEquals(List.of("LECHE"), productsDB.getQueriedIDs());
        assertAmount("1.65", receipt.getTotal());
    }

    @Test
    void closedReceiptIsCheckedBeforeTheProductExists() throws Exception {
        receipt.addTaxes(new BigDecimal("21"));

        assertThrows(IsClosedException.class, () -> receipt.addLine("CAVIAR", 1));
    }

    @Test
    void addTaxesTwiceThrows() throws Exception {
        receipt.addLine("LECHE", 1);
        receipt.addTaxes(new BigDecimal("10"));

        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
        assertAmount("1.65", receipt.getTotal());
    }

    // ---- Argumentos inválidos ----

    @ParameterizedTest
    @ValueSource(ints = {0, -3})
    void nonPositiveUnitsAreRejectedWithoutQueryingTheDatabase(int numUnits) {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine("LECHE", numUnits));
        assertTrue(productsDB.getQueriedIDs().isEmpty());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    void blankProductIDIsRejected(String productID) {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(productID, 1));
        assertTrue(productsDB.getQueriedIDs().isEmpty());
    }

    @Test
    void invalidPercentageIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> receipt.addTaxes(null));
        assertThrows(IllegalArgumentException.class, () -> receipt.addTaxes(new BigDecimal("-5")));
    }

    @Test
    void receiptNeedsADatabase() {
        assertThrows(IllegalArgumentException.class, () -> new Receipt(null));
    }
}
