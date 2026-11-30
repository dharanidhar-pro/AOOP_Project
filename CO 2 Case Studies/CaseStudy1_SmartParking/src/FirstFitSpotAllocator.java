package case1;

import java.util.Optional;

/** Selects the first available spot that supports the vehicle. */
public final class FirstFitSpotAllocator implements SpotAllocator {
    @Override
    public Optional<ParkingTicket> allocate(Vehicle vehicle, ParkingLot lot) {
        validate(vehicle, lot);
        for (ParkingSpot spot : lot.getSpots()) {
            if (!spot.isOccupied() && spot.supports(vehicle)) {
                return lot.reserve(spot, vehicle);
            }
        }
        return Optional.empty();
    }

    static void validate(Vehicle vehicle, ParkingLot lot) {
        if (vehicle == null || lot == null) {
            throw new IllegalArgumentException("Vehicle and lot are required");
        }
    }
}
