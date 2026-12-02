package case1.domain;

import case1.ports.*;
import java.util.Objects;

/** Application/domain service. It knows only domain ports, never vendor infrastructure. */
public final class NavigationService {
    private final GpsPort gps;
    private final RoutePlannerPort planner;
    private final RouteRepositoryPort repository;
    private final DeliveryNotifierPort notifier;

    public NavigationService(GpsPort gps, RoutePlannerPort planner,
                             RouteRepositoryPort repository, DeliveryNotifierPort notifier) {
        this.gps = Objects.requireNonNull(gps);
        this.planner = Objects.requireNonNull(planner);
        this.repository = Objects.requireNonNull(repository);
        this.notifier = Objects.requireNonNull(notifier);
    }

    public Route planDelivery(String destination) {
        if (destination == null || destination.isBlank())
            throw new IllegalArgumentException("Destination is required");
        Location origin = gps.currentLocation();
        Route route = planner.calculate(origin, new Location(destination));
        repository.save(route);
        notifier.routePlanned(route);
        return route;
    }
}