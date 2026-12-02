package case2.services;
import case2.ports.DiscountPolicy;
public final class PercentageDiscount implements DiscountPolicy {
    private final double percentage;
    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) throw new IllegalArgumentException("Discount must be 0..100");
        this.percentage = percentage;
    }
    public double finalPrice(double subtotal) { return subtotal * (1 - percentage / 100.0); }
}