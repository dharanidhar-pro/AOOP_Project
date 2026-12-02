package case1;

import java.util.*;

/** Reusable contract tests executed against every SpotAllocator implementation. */
public final class ContractTestSuite {
    private int passed;
    private int failed;

    private ParkingLot newLot() {
        return new ParkingLot(List.of(
                new ParkingSpot("C-01", "A", EnumSet.of(VehicleType.CAR)),
                new ParkingSpot("M-01", "A", EnumSet.of(VehicleType.MOTORCYCLE)),
                new ParkingSpot("MIX-01", "B", EnumSet.allOf(VehicleType.class))));
    }

    private void check(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (Throwable ex) {
            failed++;
            System.out.println("[FAIL] " + name + " -> " + ex.getMessage());
        }
    }

    private void runValidContract(String label, SpotAllocator allocator) {
        System.out.println("\nTesting " + label);
        check("successful allocation reserves an eligible spot", () -> {
            ParkingLot lot = newLot();
            Vehicle car = new Vehicle("TS09AB1234", VehicleType.CAR);
            int before = lot.getAvailableCount();
            ParkingTicket ticket = allocator.allocate(car, lot).orElseThrow();
            ParkingSpot allocated = lot.getSpots().stream()
                    .filter(s -> s.getSpotId().equals(ticket.getSpotId())).findFirst().orElseThrow();
            require(allocated.isOccupied(), "successful allocation did not occupy spot");
            require(car.getRegistrationNumber().equals(allocated.getVehicleRegistration()),
                    "spot does not contain requested vehicle");
            require(lot.getAvailableCount() == before - 1, "availability count not updated");
        });
        check("no compatible available spot leaves lot unchanged", () -> {
            ParkingLot lot = new ParkingLot(List.of(
                    new ParkingSpot("V-01", "A", EnumSet.of(VehicleType.VAN))));
            Vehicle car = new Vehicle("TS09AB9999", VehicleType.CAR);
            int before = lot.getAvailableCount();
            require(allocator.allocate(car, lot).isEmpty(), "expected empty result");
            require(lot.getAvailableCount() == before, "lot changed on failure");
        });
        check("null input is rejected", () -> {
            try {
                allocator.allocate(null, newLot());
                throw new AssertionError("null vehicle was accepted");
            } catch (IllegalArgumentException expected) { }
        });
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        ContractTestSuite suite = new ContractTestSuite();
        suite.runValidContract("FirstFitSpotAllocator", new FirstFitSpotAllocator());
        suite.runValidContract("VehicleSpecificSpotAllocator", new VehicleSpecificSpotAllocator());
        suite.runValidContract("LeastOccupiedZoneSpotAllocator", new LeastOccupiedZoneSpotAllocator());
        suite.runValidContract("SaboteurSpotAllocator (expected failure)", new SaboteurSpotAllocator());
        System.out.println("\nContract tests: " + suite.passed + " passed, " + suite.failed + " failed.");
        System.out.println("The saboteur is expected to fail the successful-allocation postcondition.");
    }
}
