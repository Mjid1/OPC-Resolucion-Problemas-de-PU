package problema8;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Doble de ReceiptPrinter que registra, en orden, cada llamada recibida para
 * que el test pueda comprobar qué se ha impreso.
 */
class ReceiptPrinterSpy implements ReceiptPrinter {
    private final List<String> calls = new ArrayList<>();

    @Override
    public void init() {
        calls.add("init()");
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        calls.add("addProduct(" + description + ", " + quantity + ", " + price.toPlainString() + ")");
    }

    @Override
    public void addTaxes(BigDecimal taxes) {
        calls.add("addTaxes(" + taxes.toPlainString() + ")");
    }

    @Override
    public void print(BigDecimal total) {
        calls.add("print(" + total.toPlainString() + ")");
    }

    @Override
    public String getOutput() {
        return String.join("\n", calls);
    }

    List<String> getCalls() {
        return List.copyOf(calls);
    }
}
