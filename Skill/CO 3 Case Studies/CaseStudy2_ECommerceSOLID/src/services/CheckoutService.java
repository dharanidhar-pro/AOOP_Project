package case2.services;
import case2.domain.Order;
import case2.ports.*;
import java.util.Objects;
/** Coordinates checkout without knowing concrete payment or delivery vendors. */
public final class CheckoutService {
    private final PaymentProcessor payment;
    private final DeliveryService delivery;
    private final DiscountPolicy discount;
    public CheckoutService(PaymentProcessor payment, DeliveryService delivery, DiscountPolicy discount) {
        this.payment=Objects.requireNonNull(payment); this.delivery=Objects.requireNonNull(delivery); this.discount=Objects.requireNonNull(discount);
    }
    public void checkout(Order order) {
        double total = discount.finalPrice(order.subtotal());
        if (total < 0 || total > order.subtotal()) throw new IllegalStateException("Discount policy violated price contract");
        PaymentReceipt receipt = payment.pay(order.orderId(), total);
        if (!receipt.successful()) throw new IllegalStateException("Payment failed; delivery not dispatched");
        System.out.println("INVOICE: " + order.orderId() + " total Rs." + total + " transaction " + receipt.transactionId());
        System.out.println("DELIVERY: " + delivery.dispatch(order.orderId()));
    }
}