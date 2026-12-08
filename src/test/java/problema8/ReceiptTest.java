package problema8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    private ProductsDBStub productsDB;
    private ReceiptPrinterSpy printer;
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        productsDB = new ProductsDBStub();
        productsDB.addProduct("LECHE", "Leche entera 1L", "1.50");
        productsDB.addProduct("PAN", "Barra de pan", "0.80");
        printer = new ReceiptPrinterSpy();
        receipt = new Receipt(productsDB, printer);
    }

    private static BigDecimal percent(String value) {
        return new BigDecimal(value);
    }

    // ---- printReceipt ----

    @Test
    void printingAnOpenReceiptThrowsAndPrintsNothing() throws Exception {
        receipt.addLine("LECHE", 1);

        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
        assertTrue(printer.getCalls().isEmpty());
    }

    @Test
    void printingAnEmptyClosedReceipt() throws Exception {
        receipt.addTaxes(percent("21"));

        receipt.printReceipt();

        assertEquals(List.of(
                "init()",
                "addTaxes(0.00)",
                "print(0.00)"), printer.getCalls());
    }

    @Test
    void printingAReceiptWithOneLine() throws Exception {
        receipt.addLine("LECHE", 2);      // 3.00
        receipt.addTaxes(percent("10"));  // 0.30

        receipt.printReceipt();

        assertEquals(List.of(
                "init()",
                "addProduct(Leche entera 1L, 2, 1.50)",
                "addTaxes(0.30)",
                "print(3.30)"), printer.getCalls());
    }

    @Test
    void printingAReceiptWithSeveralLinesKeepsTheirOrder() throws Exception {
        receipt.addLine("PAN", 3);        // 2.40
        receipt.addLine("LECHE", 2);      // 3.00
        receipt.addLine("PAN", 1);        // 0.80
        receipt.addTaxes(percent("21"));  // 6.20 * 21% = 1.302 -> 1.30

        receipt.printReceipt();

        assertEquals(List.of(
                "init()",
                "addProduct(Barra de pan, 3, 0.80)",
                "addProduct(Leche entera 1L, 2, 1.50)",
                "addProduct(Barra de pan, 1, 0.80)",
                "addTaxes(1.30)",
                "print(7.50)"), printer.getCalls());
    }

    @Test
    void printedTotalIsTheReceiptTotal() throws Exception {
        receipt.addLine("PAN", 7);
        receipt.addTaxes(percent("21"));

        receipt.printReceipt();

        List<String> calls = printer.getCalls();
        assertEquals("print(" + receipt.getTotal().toPlainString() + ")", calls.get(calls.size() - 1));
    }

    @Test
    void productRemovedFromTheDatabaseBeforePrintingThrowsAndPrintsNothing() throws Exception {
        receipt.addLine("LECHE", 1);
        receipt.addLine("PAN", 1);
        receipt.addTaxes(percent("21"));
        productsDB.removeProduct("PAN");

        assertThrows(DoesNotExistException.class, () -> receipt.printReceipt());
        assertTrue(printer.getCalls().isEmpty());
    }

    @Test
    void printingIsCheckedForClosedBeforeLookingUpProducts() throws Exception {
        receipt.addLine("LECHE", 1);
        productsDB.removeProduct("LECHE");

        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
    }

    // ---- El resto de operaciones siguen funcionando como en el Problema 5 ----

    @Test
    void addLineWithUnknownProductThrows() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("CAVIAR", 1));
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void addLineOnClosedReceiptThrows() throws Exception {
        receipt.addTaxes(percent("21"));

        assertThrows(IsClosedException.class, () -> receipt.addLine("LECHE", 1));
    }

    @Test
    void addTaxesTwiceThrows() throws Exception {
        receipt.addTaxes(percent("21"));

        assertThrows(IsClosedException.class, () -> receipt.addTaxes(percent("21")));
    }

    @Test
    void totalUsesThePricesFromTheDatabase() throws Exception {
        receipt.addLine("LECHE", 2);
        receipt.addLine("PAN", 3);

        assertEquals(0, new BigDecimal("5.40").compareTo(receipt.getTotal()));
    }

    @Test
    void receiptNeedsADatabaseAndAPrinter() {
        assertThrows(IllegalArgumentException.class, () -> new Receipt(null, printer));
        assertThrows(IllegalArgumentException.class, () -> new Receipt(productsDB, null));
    }

    // ---- Con la impresora real: el texto completo del recibo ----

    @Test
    void fullTextWithTheRealPrinter() throws Exception {
        TextReceiptPrinter textPrinter = new TextReceiptPrinter();
        Receipt realReceipt = new Receipt(productsDB, textPrinter);
        realReceipt.addLine("LECHE", 2);
        realReceipt.addLine("PAN", 3);
        realReceipt.addTaxes(percent("21"));  // 5.40 * 21% = 1.134 -> 1.13

        realReceipt.printReceipt();

        assertEquals("Acme S.A.\n"
                + "Leche entera 1L\t2\t1.50\n"
                + "Barra de pan\t3\t0.80\n"
                + "TAXES\t1.13\n"
                + "----------\n"
                + "TOTAL\t6.53\n", textPrinter.getOutput());
    }
}
