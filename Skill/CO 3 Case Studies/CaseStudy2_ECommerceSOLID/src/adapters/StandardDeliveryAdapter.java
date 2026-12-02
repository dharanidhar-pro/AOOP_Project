package case2.adapters;
import case2.ports.DeliveryService;
public final class StandardDeliveryAdapter implements DeliveryService {
    public String dispatch(String orderId) { return "Standard shipment created for " + orderId; }
}