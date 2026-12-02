package case2.factories;
import case2.domain.*;
import java.util.*;
/** Builder is useful when order construction has optional and mandatory parts. */
public final class OrderBuilder {
    private String id;
    private final List<Product> products = new ArrayList<>();
    public OrderBuilder id(String id) { this.id=id; return this; }
    public OrderBuilder add(Product product) { products.add(Objects.requireNonNull(product)); return this; }
    public Order build() { return new Order(id, products); }
}