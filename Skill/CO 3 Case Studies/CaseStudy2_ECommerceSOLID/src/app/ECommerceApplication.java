package case2.app;
import case2.adapters.*;
import case2.domain.*;
import case2.factories.*;
import case2.services.*;
public final class ECommerceApplication {
    public static void main(String[] args) {
        CatalogueFamilyFactory catalogue = new ElectronicsCatalogueFactory();
        Order order = new OrderBuilder().id("ORD-1001")
                .add(catalogue.createPrimaryProduct()).add(catalogue.createAccessory()).build();
        var checkout = new CheckoutService(new UpiPaymentAdapter(), new StandardDeliveryAdapter(), new PercentageDiscount(10));
        checkout.checkout(order);
    }
}