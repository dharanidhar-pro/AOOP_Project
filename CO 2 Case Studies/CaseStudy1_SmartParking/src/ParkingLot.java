package case1;

import java.util.*;

/** Owns the registered parking spots and enforces uniqueness and reservation rules. */
public final class ParkingLot {
    private final List<ParkingSpot> spots;

    public ParkingLot(List<ParkingSpot> spots) {
        if (spots == null) throw new IllegalArgumentException("Spots cannot be null");
        Set<String> ids = new HashSet<>();
        for (ParkingSpot spot : spots) {
            if (spot == null || !ids.add(spot.getSpotId())) {
                throw new IllegalArgumentException("Spots must be non-null and have unique IDs");
            }
        }
        this.spots = new ArrayList<>(spots);
    }

    public List<ParkingSpot> getSpots() {
        return Collections.unmodifiableList(spots);
    }

    public int getAvailableCount() {
        return (int) spots.stream().filter(s -> !s.isOccupied()).count();
    }

    public Optional<ParkingTicket> reserve(ParkingSpot spot, Vehicle vehicle) {
        if (!spots.contains(spot)) throw new IllegalArgumentException("Spot does not belong to this lot");
        if (spot.isOccupied() || !spot.supports(vehicle)) return Optional.empty();
        spot.occupy(vehicle);
        return Optional.of(new ParkingTicket(UUID.randomUUID().toString(),
                vehicle.getRegistrationNumber(), spot.getSpotId()));
    }
}
