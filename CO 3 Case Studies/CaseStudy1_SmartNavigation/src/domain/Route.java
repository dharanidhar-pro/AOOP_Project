package case1.domain;

public record Route(Location origin, Location destination, double distanceKm) {
    public Route {
        if (origin == null || destination == null) throw new IllegalArgumentException("Route endpoints are required");
        if (distanceKm < 0) throw new IllegalArgumentException("Distance cannot be negative");
    }
    public String summary() {
        return origin.name() + " -> " + destination.name() + " (" + distanceKm + " km)";
    }
}