package case2.domain;
import java.util.*;
public final class Order {
    private final String orderId;
    private final List<Product> products;
    public Order(String orderId, List<Product> products) {
        if (orderId == null || orderId.isBlank() || products == null || products.isEmpty()) throw new IllegalArgumentException("Order ID and products required");
        this.orderId = orderId; this.products = List.copyOf(products);
    }
    public String orderId() { return orderId; }
    public List<Product> products() { return products; }
    public double subtotal() { return products.stream().mapToDouble(Product::price).sum(); }
}