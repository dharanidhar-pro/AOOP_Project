package case1;

import java.util.EnumSet;
import java.util.List;

public final class ParkingDemo {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(List.of(
                new ParkingSpot("A-01", "North", EnumSet.of(VehicleType.CAR)),
                new ParkingSpot("A-02", "North", EnumSet.allOf(VehicleType.class)),
                new ParkingSpot("B-01", "South", EnumSet.of(VehicleType.MOTORCYCLE))));
        Vehicle vehicle = new Vehicle("TS10CD4567", VehicleType.CAR);
        SpotAllocator allocator = new FirstFitSpotAllocator();
        allocator.allocate(vehicle, lot).ifPresentOrElse(
                ticket -> System.out.println("Allocation successful: " + ticket),
                () -> System.out.println("No suitable spot available"));
        System.out.println("Available spaces: " + lot.getAvailableCount());
    }
}
