package case4.events;
import case4.domain.ElevatorEvent;
import java.util.*;
/** Synchronous in-memory Observer publisher. */
public final class EventPublisher {
    private final List<EventListener> listeners=new ArrayList<>();
    public void subscribe(EventListener listener){listeners.add(Objects.requireNonNull(listener));}
    public void unsubscribe(EventListener listener){listeners.remove(listener);}
    public void publish(ElevatorEvent event){for(EventListener listener:List.copyOf(listeners))listener.onEvent(event);}
    public int subscriberCount(){return listeners.size();}
}