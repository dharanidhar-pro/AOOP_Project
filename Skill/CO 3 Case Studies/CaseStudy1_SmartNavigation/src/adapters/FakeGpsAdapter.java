package case1.adapters;
import case1.domain.Location;
import case1.ports.GpsPort;
public final class FakeGpsAdapter implements GpsPort {
    private final Location location;
    public FakeGpsAdapter(Location location) { this.location = location; }
    public Location currentLocation() { return location; }
}