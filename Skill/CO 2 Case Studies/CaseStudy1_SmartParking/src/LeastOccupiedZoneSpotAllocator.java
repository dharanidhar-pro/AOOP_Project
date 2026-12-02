package case1;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Chooses an eligible spot from the zone with the fewest occupied spaces. */
public final class LeastOccupiedZoneSpotAllocator implements SpotAllocator {
    @Override
    public Optional<ParkingTicket> allocate(Vehicle vehicle, ParkingLot lot) {
        FirstFitSpotAllocator.validate(vehicle, lot);
        Map<String, Long> occupancy = lot.getSpots().stream()
                .collect(Collectors.groupingBy(ParkingSpot::getZone,
                        Collectors.summingLong(s -> s.isOccupied() ? 1 : 0)));
        return lot.getSpots().stream()
                .filter(s -> !s.isOccupied() && s.supports(vehicle))
                .min(Comparator.comparingLong((ParkingSpot s) -> occupancy.get(s.getZone()))
                        .thenComparing(ParkingSpot::getSpotId))
                .flatMap(s -> lot.reserve(s, vehicle));
    }
}
