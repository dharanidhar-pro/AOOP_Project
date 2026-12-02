package case1.app;
import case1.adapters.*;
import case1.domain.*;
import case1.domain.NavigationService;

public final class NavigationTests {
    public static void main(String[] args) {
        var repository = new InMemoryRouteRepository();
        var service = new NavigationService(new FakeGpsAdapter(new Location("Hyderabad")),
                new SimpleRoutePlanner(), repository, route -> {});
        Route route = service.planDelivery("Warangal");
        check(route.origin().name().equals("Hyderabad"), "origin is supplied by GPS port");
        check(repository.findAll().size() == 1, "route is saved");
        check(route.distanceKm() >= 0, "distance is non-negative");
        expectFailure(() -> service.planDelivery(" "), "blank destination rejected");
        System.out.println("PASS 1: GPS port supplies origin");
        System.out.println("PASS 2: route is calculated and saved");
        System.out.println("PASS 3: invalid destination is rejected");
    }
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
    private static void expectFailure(Runnable action, String message) {
        try { action.run(); throw new AssertionError(message); } catch (IllegalArgumentException expected) { }
    }
}