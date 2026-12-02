package case4;

import java.util.List;

public final class PaymentDemo {
    public static void main(String[] args) {
        List<PaymentProcessor> processors = List.of(
                new CreditCardPaymentProcessor(),
                new UpiPaymentProcessor(),
                new NetBankingPaymentProcessor());

        for (PaymentProcessor processor : processors) {
            PaymentResult result = processor.process(
                    new PaymentRequest("ORDER-500", 12_500, "INR"));
            System.out.println(processor.getProcessorName() + ": "
                    + result.getStatus() + " | transaction=" + result.getTransactionId()
                    + " | amount=" + result.getAmountPaise() + " paise");
        }
    }
}
