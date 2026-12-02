package case1.adapters;
import case1.domain.Route;
import case1.ports.DeliveryNotifierPort;
public final class ConsoleDeliveryNotifier implements DeliveryNotifierPort {
    public void routePlanned(Route route) { System.out.println("NOTIFICATION: Route planned " + route.summary()); }
}