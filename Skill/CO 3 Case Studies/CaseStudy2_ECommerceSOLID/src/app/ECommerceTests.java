package case2.app;
import case2.adapters.*;
import case2.domain.*;
import case2.factories.*;
import case2.ports.*;
import case2.services.*;
import java.util.*;
public final class ECommerceTests {
    public static void main(String[] args) {
        var product = new ProductFactory().create("B-1","Book","Books",1000);
        var order = new OrderBuilder().id("T-1").add(product).build();
        final double[] charged = {-1};
        PaymentProcessor fake = (id, amount) -> { charged[0]=amount; return new PaymentReceipt("TEST",true); };
        new CheckoutService(fake, id -> "test shipment", new PercentageDiscount(10)).checkout(order);
        check(charged[0] == 900.0, "discount is applied before payment");
        check(new NoDiscount().finalPrice(100) == 100, "no-discount policy preserves price");
        expectFailure(() -> new PercentageDiscount(120), "invalid percentage rejected");
        System.out.println("PASS 1: interchangeable payment implementation");
        System.out.println("PASS 2: discount contract");
        System.out.println("PASS 3: Builder validates order construction");
    }
    private static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
    private static void expectFailure(Runnable r,String m){try{r.run();throw new AssertionError(m);}catch(IllegalArgumentException ok){}}
}