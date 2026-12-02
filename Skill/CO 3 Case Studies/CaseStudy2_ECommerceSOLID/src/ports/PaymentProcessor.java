package case2.ports;
public interface PaymentProcessor { PaymentReceipt pay(String orderId, double amount); }
