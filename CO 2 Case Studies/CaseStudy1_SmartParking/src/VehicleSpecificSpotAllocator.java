package case1;

import java.util.Comparator;
import java.util.Optional;

/** Prefers a spot dedicated to exactly the requested vehicle type. */
public final class VehicleSpecificSpotAllocator implements SpotAllocator {
    @Override
    public Optional<ParkingTicket> allocate(Vehicle vehicle, ParkingLot lot) {
        FirstFitSpotAllocator.validate(vehicle, lot);
        return lot.getSpots().stream()
                .filter(s -> !s.isOccupied() && s.supports(vehicle))
                .sorted(Comparator
                        .comparing((ParkingSpot s) -> s.getSupportedTypes().size() != 1)
                        .thenComparing(ParkingSpot::getSpotId))
                .findFirst()
                .flatMap(s -> lot.reserve(s, vehicle));
    }
}
