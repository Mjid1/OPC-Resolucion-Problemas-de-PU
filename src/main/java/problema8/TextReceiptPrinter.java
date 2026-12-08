package problema8;

import java.math.BigDecimal;

/**
 * Implementación real de ReceiptPrinter que genera el recibo como texto.
 */
public class TextReceiptPrinter implements ReceiptPrinter {
    static final String HEADER = "Acme S.A.";
    static final String SEPARATOR = "----------";

    private final StringBuilder output = new StringBuilder();

    @Override
    public void init() {
        output.append(HEADER).append('\n');
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        output.append(description).append('\t')
                .append(quantity).append('\t')
                .append(price.toPlainString()).append('\n');
    }

    @Override
    public void addTaxes(BigDecimal taxes) {
        output.append("TAXES\t").append(taxes.toPlainString()).append('\n');
    }

    @Override
    public void print(BigDecimal total) {
        output.append(SEPARATOR).append('\n');
        output.append("TOTAL\t").append(total.toPlainString()).append('\n');
    }

    @Override
    public String getOutput() {
        return output.toString();
    }
}
