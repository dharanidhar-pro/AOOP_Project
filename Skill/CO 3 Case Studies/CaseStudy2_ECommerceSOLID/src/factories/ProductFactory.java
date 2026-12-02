package case2.factories;
import case2.domain.Product;
/** Factory Method-style creation entry point for catalogue products. */
public class ProductFactory {
    public Product create(String sku, String name, String category, double price) {
        return new Product(sku, name, category, price);
    }
}