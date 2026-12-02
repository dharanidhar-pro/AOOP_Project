package case2.services;
import case2.ports.DiscountPolicy;
public final class NoDiscount implements DiscountPolicy {
    public double finalPrice(double subtotal) { return subtotal; }
}