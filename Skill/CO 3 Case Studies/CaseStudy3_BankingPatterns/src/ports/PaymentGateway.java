package case3.ports;
public interface PaymentGateway { GatewayResult charge(String accountReference, long amountInPaise); }
