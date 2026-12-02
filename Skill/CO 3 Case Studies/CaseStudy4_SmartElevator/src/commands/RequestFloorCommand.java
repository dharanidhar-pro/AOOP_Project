package case4.commands;
import case4.domain.Elevator;
public record RequestFloorCommand(int floor) implements ElevatorCommand {
    public void execute(Elevator elevator){elevator.requestFloor(floor);}
    public String description(){return "Request floor "+floor;}
}