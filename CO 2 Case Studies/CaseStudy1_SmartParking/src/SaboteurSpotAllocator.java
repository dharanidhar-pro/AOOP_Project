package case1;

import java.util.Optional;

/**
 * Intentionally broken implementation for contract testing.
 * It returns a plausible ticket but does not reserve the spot.
 */
public final class SaboteurSpotAllocator implements SpotAllocator {
    @Override
    public Optional<ParkingTicket> allocate(Vehicle vehicle, ParkingLot lot) {
        FirstFitSpotAllocator.validate(vehicle, lot);
        return lot.getSpots().stream()
                .filter(s -> !s.isOccupied() && s.supports(vehicle))
                .findFirst()
                .map(s -> new ParkingTicket("SABOTEUR", vehicle.getRegistrationNumber(), s.getSpotId()));
    }
}
