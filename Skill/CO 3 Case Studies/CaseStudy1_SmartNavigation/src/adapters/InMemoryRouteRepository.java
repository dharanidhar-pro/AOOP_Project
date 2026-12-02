package case1.adapters;
import case1.domain.Route;
import case1.ports.RouteRepositoryPort;
import java.util.*;
public final class InMemoryRouteRepository implements RouteRepositoryPort {
    private final List<Route> routes = new ArrayList<>();
    public void save(Route route) { routes.add(route); }
    public List<Route> findAll() { return List.copyOf(routes); }
}