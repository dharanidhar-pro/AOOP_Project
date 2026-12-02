package case1;

/** Immutable confirmation of a successful parking allocation. */
public final class ParkingTicket {
    private final String ticketId;
    private final String vehicleRegistration;
    private final String spotId;

    public ParkingTicket(String ticketId, String vehicleRegistration, String spotId) {
        this.ticketId = ticketId;
        this.vehicleRegistration = vehicleRegistration;
        this.spotId = spotId;
    }

    public String getTicketId() { return ticketId; }
    public String getVehicleRegistration() { return vehicleRegistration; }
    public String getSpotId() { return spotId; }

    @Override
    public String toString() {
        return "Ticket{" + ticketId + ", vehicle=" + vehicleRegistration + ", spot=" + spotId + "}";
    }
}
