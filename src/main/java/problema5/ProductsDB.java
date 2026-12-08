package problema5;

import java.math.BigDecimal;

/**
 * Acceso a la base de datos de productos. Al ser una interfaz, Receipt puede
 * probarse con un doble en lugar de la base de datos real.
 */
public interface ProductsDB {
    BigDecimal getPrice(String productID) throws DoesNotExistException;
}
