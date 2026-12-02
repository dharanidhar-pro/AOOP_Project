package case1;

import java.util.Optional;

/**
 * Contract for allocating a parking spot.
 *
 * <p>Class invariants: a ParkingLot contains unique spot IDs; an occupied spot
 * has one vehicle registration; an available spot has no registration; and
 * a spot only accepts vehicle types listed in its supported types.</p>
 *
 * <p>Preconditions (caller): vehicle and lot must be non-null; vehicle must
 * contain a non-blank registration and a valid type.</p>
 *
 * <p>Postconditions (implementer): if a ticket is returned, it identifies a
 * spot in the lot that is now occupied by the requested vehicle. If Optional
 * is empty, the lot's occupancy state is unchanged.</p>
 *
 * <p>Additional contract clauses not represented in the method signature:
 * (1) an allocator must not create duplicate occupancy;
 * (2) it must not alter vehicle identity or type;
 * (3) it must not reserve an incompatible spot;
 * (4) it must not partially change the lot when allocation fails;
 * (5) it must not perform hidden network, file, or console I/O;
 * (6) with the same lot ordering and state, a strategy must follow its
 * documented selection rule.</p>
 */
public interface SpotAllocator {
    /**
     * Allocates one eligible available spot.
     * @param vehicle non-null vehicle with a valid registration
     * @param lot non-null parking lot
     * @return a ticket after a successful reservation, or Optional.empty()
     *         when no eligible spot is available
     * @throws IllegalArgumentException if a precondition is violated
     */
    Optional<ParkingTicket> allocate(Vehicle vehicle, ParkingLot lot);
}
