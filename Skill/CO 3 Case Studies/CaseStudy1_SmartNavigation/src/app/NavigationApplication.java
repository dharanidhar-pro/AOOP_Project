package case1.app;
import case1.adapters.*;
import case1.domain.*;
import case1.domain.NavigationService;

/** Composition root: all concrete infrastructure is selected here. */
public final class NavigationApplication {
    public static void main(String[] args) {
        var gps = new FakeGpsAdapter(new Location("Hyderabad"));
        var repository = new InMemoryRouteRepository();
        var service = new NavigationService(gps, new SimpleRoutePlanner(), repository, new ConsoleDeliveryNotifier());
        Route route = service.planDelivery("Warangal");
        System.out.println("RESULT: " + route.summary());
        System.out.println("ROUTES SAVED: " + repository.findAll().size());
    }
}