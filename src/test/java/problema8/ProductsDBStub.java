package problema8;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Doble de ProductsDB con los productos guardados en memoria.
 */
class ProductsDBStub implements ProductsDB {
    private final Map<String, ProductDTO> products = new HashMap<>();

    void addProduct(String productID, String description, String price) {
        products.put(productID, new ProductDTO(productID, description, new BigDecimal(price)));
    }

    void removeProduct(String productID) {
        products.remove(productID);
    }

    @Override
    public ProductDTO getProduct(String productID) throws DoesNotExistException {
        ProductDTO product = products.get(productID);
        if (product == null) {
            throw new DoesNotExistException("No existe el producto " + productID);
        }
        return product;
    }
}
