package case1.adapters;
import case1.domain.*;
import case1.ports.RoutePlannerPort;
public final class SimpleRoutePlanner implements RoutePlannerPort {
    public Route calculate(Location origin, Location destination) {
        // Demonstration distance; a real adapter can call a map/routing provider.
        double distance = Math.abs(origin.name().length() - destination.name().length()) * 12.5 + 25.0;
        return new Route(origin, destination, distance);
    }
}