package case4.checks;
import case4.domain.Elevator;
@FunctionalInterface public interface RequestCheck { void validate(Elevator elevator,int floor); }
