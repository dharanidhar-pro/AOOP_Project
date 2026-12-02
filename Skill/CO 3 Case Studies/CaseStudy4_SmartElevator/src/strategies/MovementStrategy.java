package case4.strategies;
import case4.domain.Elevator;
@FunctionalInterface public interface MovementStrategy { void move(Elevator elevator,int targetFloor); }
