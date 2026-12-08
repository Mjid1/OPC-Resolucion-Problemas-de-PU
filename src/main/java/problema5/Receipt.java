package problema5;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final ProductsDB productsDB;
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed;

    /**
     * La base de datos se recibe desde fuera (inyección de dependencias) para
     * poder sustituirla por un doble en las pruebas.
     */
    public Receipt(ProductsDB productsDB) {
        if (productsDB == null) {
            throw new IllegalArgumentException("La base de datos no puede ser null");
        }
        this.productsDB = productsDB;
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
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
        subtotal = subtotal.add(pricePerUnit.multiply(BigDecimal.valueOf(numUnits)));
    }

    /**
     * Añade los impuestos (redondeados a céntimos) y cierra el recibo.
     */
    public void addTaxes(BigDecimal percent) throws IsClosedException {
        checkOpen();
        if (percent == null || percent.signum() < 0) {
            throw new IllegalArgumentException("El porcentaje de impuestos debe ser >= 0");
        }
        taxes = subtotal.multiply(percent).divide(HUNDRED, 2, RoundingMode.HALF_UP);
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal.add(taxes);
    }

    private void checkOpen() throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El recibo ya está cerrado");
        }
    }
}
