package problema5;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Doble de ProductsDB: guarda los precios en memoria y anota qué productos se
 * han consultado, para que los tests puedan comprobarlo.
 */
class ProductsDBStub implements ProductsDB {
    private final Map<String, BigDecimal> prices = new HashMap<>();
    private final List<String> queriedIDs = new ArrayList<>();

    void addProduct(String productID, String price) {
        prices.put(productID, new BigDecimal(price));
    }

    List<String> getQueriedIDs() {
        return queriedIDs;
    }

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {
        queriedIDs.add(productID);
        BigDecimal price = prices.get(productID);
        if (price == null) {
            throw new DoesNotExistException("No existe el producto " + productID);
        }
        return price;
    }
}
