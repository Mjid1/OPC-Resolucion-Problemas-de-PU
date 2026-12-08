package problema3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        checkOpen();
        if (pricePerUnit == null || pricePerUnit.signum() < 0) {
            throw new IllegalArgumentException("El precio unitario debe ser >= 0");
        }
        if (numUnits <= 0) {
            throw new IllegalArgumentException("El número de unidades debe ser > 0");
        }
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
