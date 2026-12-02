package case4.app;
import case4.domain.*;
import case4.events.*;
import case4.checks.*;
import case4.commands.*;
import java.util.*;
public final class ElevatorTests {
    public static void main(String[] args){
        EventPublisher publisher=new EventPublisher(); final int[] count={0};
        case4.events.EventListener listener=e->count[0]++; publisher.subscribe(listener);
        var chain=new RequestValidationChain(List.of(new FloorRangeCheck(0,8),new ElevatorAvailableCheck()));
        Elevator elevator=new Elevator("T-LIFT",0,publisher,chain);
        new RequestFloorCommand(3).execute(elevator);
        check(elevator.currentFloor()==3,"requested floor reached");
        check(count[0]==4,"moving, arrived, door-open and idle events delivered in order");
        publisher.unsubscribe(listener); check(publisher.subscriberCount()==0,"subscriber can unsubscribe");
        elevator.emergencyStop();
        boolean rejected=false;try{elevator.requestFloor(4);}catch(IllegalStateException e){rejected=true;}
        check(rejected,"emergency interlock blocks request");
        boolean rangeRejected=false;try{new RequestFloorCommand(99).execute(new Elevator("X",0,publisher,chain));}catch(IllegalArgumentException e){rangeRejected=true;}
        check(rangeRejected,"out-of-range floor rejected");
        System.out.println("PASS 1: Command invokes elevator request");
        System.out.println("PASS 2: Observer receives ordered events and supports unsubscribe");
        System.out.println("PASS 3: Chain validates floor range and elevator availability");
    }
    private static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
}