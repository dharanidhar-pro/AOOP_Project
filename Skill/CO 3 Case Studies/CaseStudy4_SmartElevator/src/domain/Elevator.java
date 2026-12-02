package case4.domain;
import case4.events.EventPublisher;
import case4.checks.RequestValidationChain;
import java.util.Objects;
public final class Elevator {
    private final String id;
    private final EventPublisher events;
    private final RequestValidationChain validation;
    private ElevatorState state=ElevatorState.IDLE;
    private int currentFloor;
    public Elevator(String id,int initialFloor,EventPublisher events,RequestValidationChain validation){
        this.id=Objects.requireNonNull(id);this.currentFloor=initialFloor;this.events=events;this.validation=validation;
    }
    public ElevatorState state(){return state;}
    public int currentFloor(){return currentFloor;}
    public void requestFloor(int floor){
        validation.validate(this,floor);
        if(floor==currentFloor){openDoors();return;}
        state=floor>currentFloor?ElevatorState.MOVING_UP:ElevatorState.MOVING_DOWN;
        events.publish(new ElevatorEvent(id,"MOVING",currentFloor,"Moving toward floor "+floor));
        currentFloor=floor;
        events.publish(new ElevatorEvent(id,"ARRIVED",currentFloor,"Arrived at requested floor"));
        openDoors();
    }
    private void openDoors(){
        state=ElevatorState.DOOR_OPEN;
        events.publish(new ElevatorEvent(id,"DOOR_OPEN",currentFloor,"Doors opened"));
        state=ElevatorState.IDLE;
        events.publish(new ElevatorEvent(id,"IDLE",currentFloor,"Ready for next request"));
    }
    public void emergencyStop(){
        state=ElevatorState.EMERGENCY;
        events.publish(new ElevatorEvent(id,"EMERGENCY",currentFloor,"Emergency stop activated"));
    }
    public void enterMaintenance(){
        if(state!=ElevatorState.IDLE)throw new IllegalStateException("Maintenance requires idle elevator");
        state=ElevatorState.MAINTENANCE;
        events.publish(new ElevatorEvent(id,"MAINTENANCE",currentFloor,"Maintenance mode enabled"));
    }
}