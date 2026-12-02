package case4.checks;
import case4.domain.*;
public final class ElevatorAvailableCheck implements RequestCheck {
    public void validate(Elevator elevator,int floor){
        if(elevator.state()==ElevatorState.EMERGENCY||elevator.state()==ElevatorState.MAINTENANCE)
            throw new IllegalStateException("Elevator is unavailable");
    }
}