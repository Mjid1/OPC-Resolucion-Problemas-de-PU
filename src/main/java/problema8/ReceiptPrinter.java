package problema8;

import java.math.BigDecimal;

/**
 * Impresora de recibos. Receipt sólo depende de esta interfaz, así que en las
 * pruebas puede sustituirse por un doble que registre lo que se imprime.
 */
public interface ReceiptPrinter {
    void init();

    void addProduct(String description, int quantity, BigDecimal price);

    void addTaxes(BigDecimal taxes);

    void print(BigDecimal total);

    String getOutput();
}
