package case4.commands;
import case4.domain.Elevator;
public interface ElevatorCommand { void execute(Elevator elevator); String description(); }
