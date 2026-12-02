package case2.factories;
import case2.domain.Product;
import java.util.List;
public final class ElectronicsCatalogueFactory implements CatalogueFamilyFactory {
    public Product createPrimaryProduct() { return new Product("EL-01","Laptop","Electronics",50000); }
    public Product createAccessory() { return new Product("EL-02","Laptop Sleeve","Accessory",1200); }
    public List<Product> createStarterBundle() { return List.of(createPrimaryProduct(), createAccessory()); }
}