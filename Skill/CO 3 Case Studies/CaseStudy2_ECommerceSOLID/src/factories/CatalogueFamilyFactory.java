package case2.factories;
import case2.domain.Product;
import java.util.List;
/** Abstract Factory example: creates a consistent family for one catalogue. */
public interface CatalogueFamilyFactory {
    Product createPrimaryProduct();
    Product createAccessory();
    List<Product> createStarterBundle();
}