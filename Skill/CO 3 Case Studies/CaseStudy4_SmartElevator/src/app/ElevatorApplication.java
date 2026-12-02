package case4.app;
import case4.domain.*;
import case4.events.*;
import case4.checks.*;
import case4.commands.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public final class ElevatorApplication {
    public static void main(String[] args){
        EventPublisher publisher=new EventPublisher();
        case4.events.EventListener display=e->System.out.println("EVENT "+e.type()+" | floor "+e.floor()+" | "+e.message());
        publisher.subscribe(display);
        var checks=new RequestValidationChain(List.of(new FloorRangeCheck(0,10),new ElevatorAvailableCheck()));
        Elevator elevator=new Elevator("LIFT-1",0,publisher,checks);
        ElevatorCommand request=new RequestFloorCommand(5);
        System.out.println("COMMAND: "+request.description());
        request.execute(elevator);
        Predicate<Integer> validFloor=f->f>=0&&f<=10;
        Function<Integer,String> label=f->"Floor "+f;
        Consumer<String> displayText=System.out::println;
        Supplier<String> status=()->"Current state: "+elevator.state();
        if(validFloor.test(5))displayText.accept(label.apply(5));
        System.out.println(status.get());
        long processed=IntStream.rangeClosed(1,5).filter(f -> validFloor.test(f)).count();
        System.out.println("Sequential stream valid values: "+processed);
        System.out.println("Four Boolean flags would create "+(1<<4)+" combinations.");
    }
}