package case4.events;
import case4.domain.ElevatorEvent;
@FunctionalInterface public interface EventListener { void onEvent(ElevatorEvent event); }
