package case1;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/** A spot has a stable identifier, a zone, supported vehicle types and occupancy state. */
public final class ParkingSpot {
    private final String spotId;
    private final String zone;
    private final Set<VehicleType> supportedTypes;
    private boolean occupied;
    private String vehicleRegistration;

    public ParkingSpot(String spotId, String zone, Set<VehicleType> supportedTypes) {
        if (spotId == null || spotId.isBlank() || zone == null || zone.isBlank()) {
            throw new IllegalArgumentException("Spot ID and zone are required");
        }
        if (supportedTypes == null || supportedTypes.isEmpty()) {
            throw new IllegalArgumentException("At least one supported vehicle type is required");
        }
        this.spotId = spotId;
        this.zone = zone;
        this.supportedTypes = Collections.unmodifiableSet(EnumSet.copyOf(supportedTypes));
    }

    public String getSpotId() { return spotId; }
    public String getZone() { return zone; }
    public Set<VehicleType> getSupportedTypes() { return supportedTypes; }
    public boolean isOccupied() { return occupied; }
    public String getVehicleRegistration() { return vehicleRegistration; }

    public boolean supports(Vehicle vehicle) {
        return vehicle != null && supportedTypes.contains(vehicle.getType());
    }

    void occupy(Vehicle vehicle) {
        if (occupied) throw new IllegalStateException("Spot is already occupied");
        if (!supports(vehicle)) throw new IllegalArgumentException("Vehicle is not permitted in this spot");
        occupied = true;
        vehicleRegistration = vehicle.getRegistrationNumber();
    }

    public void release() {
        if (!occupied) throw new IllegalStateException("Spot is already available");
        occupied = false;
        vehicleRegistration = null;
    }
}
