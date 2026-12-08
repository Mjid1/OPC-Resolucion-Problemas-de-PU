package problema8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TextReceiptPrinterTest {

    private TextReceiptPrinter printer;

    @BeforeEach
    void setUp() {
        printer = new TextReceiptPrinter();
    }

    @Test
    void outputIsEmptyAtTheBeginning() {
        assertEquals("", printer.getOutput());
    }

    @Test
    void initAddsTheHeader() {
        printer.init();

        assertEquals("Acme S.A.\n", printer.getOutput());
    }

    @Test
    void addProductAddsATabSeparatedLine() {
        printer.addProduct("Barra de pan", 3, new BigDecimal("0.80"));

        assertEquals("Barra de pan\t3\t0.80\n", printer.getOutput());
    }

    @Test
    void addTaxesAddsTheTaxesLine() {
        printer.addTaxes(new BigDecimal("1.13"));

        assertEquals("TAXES\t1.13\n", printer.getOutput());
    }

    @Test
    void printAddsTheSeparatorAndTheTotal() {
        printer.print(new BigDecimal("6.53"));

        assertEquals("----------\nTOTAL\t6.53\n", printer.getOutput());
    }

    @Test
    void amountsArePrintedWithoutScientificNotation() {
        printer.print(new BigDecimal("1E+3"));

        assertEquals("----------\nTOTAL\t1000\n", printer.getOutput());
    }

    @Test
    void completeReceipt() {
        printer.init();
        printer.addProduct("Leche entera 1L", 2, new BigDecimal("1.50"));
        printer.addProduct("Barra de pan", 3, new BigDecimal("0.80"));
        printer.addTaxes(new BigDecimal("1.13"));
        printer.print(new BigDecimal("6.53"));

        assertEquals("Acme S.A.\n"
                + "Leche entera 1L\t2\t1.50\n"
                + "Barra de pan\t3\t0.80\n"
                + "TAXES\t1.13\n"
                + "----------\n"
                + "TOTAL\t6.53\n", printer.getOutput());
    }
}
