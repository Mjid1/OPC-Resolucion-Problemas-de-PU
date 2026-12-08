package problema8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final ProductsDB productsDB;
    private final ReceiptPrinter printer;
    private final List<Line> lines = new ArrayList<>();
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed;

    /**
     * La base de datos y la impresora se reciben desde fuera (inyección de
     * dependencias) para poder sustituirlas por dobles en las pruebas.
     */
    public Receipt(ProductsDB productsDB, ReceiptPrinter printer) {
        if (productsDB == null || printer == null) {
            throw new IllegalArgumentException("La base de datos y la impresora no pueden ser null");
        }
        this.productsDB = productsDB;
        this.printer = printer;
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        checkOpen();
        if (productID == null || productID.isBlank()) {
            throw new IllegalArgumentException("El identificador de producto no puede estar vacío");
        }
        if (numUnits <= 0) {
            throw new IllegalArgumentException("El número de unidades debe ser > 0");
        }
        ProductDTO product = productsDB.getProduct(productID);
        lines.add(new Line(productID, numUnits, product.getPrice()));
    }

    /**
     * Añade los impuestos (redondeados a céntimos) y cierra el recibo.
     */
    public void addTaxes(BigDecimal percent) throws IsClosedException {
        checkOpen();
        if (percent == null || percent.signum() < 0) {
            throw new IllegalArgumentException("El porcentaje de impuestos debe ser >= 0");
        }
        taxes = subtotal().multiply(percent).divide(HUNDRED, 2, RoundingMode.HALF_UP);
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal().add(taxes);
    }

    /**
     * Imprime el recibo. Las descripciones se obtienen de la base de datos antes
     * de empezar a imprimir, así que si falta algún producto no se imprime nada.
     */
    public void printReceipt() throws DoesNotExistException, IsNotClosedException {
        if (!closed) {
            throw new IsNotClosedException("No se puede imprimir un recibo sin cerrar");
        }
        List<String> descriptions = new ArrayList<>();
        for (Line line : lines) {
            descriptions.add(productsDB.getProduct(line.productID()).getDescription());
        }

        printer.init();
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            printer.addProduct(descriptions.get(i), line.numUnits(), line.pricePerUnit());
        }
        printer.addTaxes(taxes);
        printer.print(getTotal());
    }

    private BigDecimal subtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Line line : lines) {
            subtotal = subtotal.add(line.pricePerUnit().multiply(BigDecimal.valueOf(line.numUnits())));
        }
        return subtotal;
    }

    private void checkOpen() throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El recibo ya está cerrado");
        }
    }

    private record Line(String productID, int numUnits, BigDecimal pricePerUnit) {
    }
}
