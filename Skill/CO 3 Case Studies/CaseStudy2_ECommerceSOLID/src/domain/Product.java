package case2.domain;
public record Product(String sku, String name, String category, double price) {
    public Product {
        if (sku == null || sku.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("SKU and name required");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
    }
}