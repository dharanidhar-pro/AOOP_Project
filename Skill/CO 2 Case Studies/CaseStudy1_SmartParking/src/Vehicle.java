package case1;

/** Immutable identity and type of a vehicle entering the parking lot. */
public final class Vehicle {
    private final String registrationNumber;
    private final VehicleType type;

    public Vehicle(String registrationNumber, VehicleType type) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required");
        }
        if (type == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }
        this.registrationNumber = registrationNumber.trim().toUpperCase();
        this.type = type;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public VehicleType getType() { return type; }
}
