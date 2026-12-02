package case4.checks;
import case4.domain.Elevator;
import java.util.*;
/** Chain of Responsibility: checks execute in configured order. */
public final class RequestValidationChain {
    private final List<RequestCheck> checks;
    public RequestValidationChain(List<RequestCheck> checks){this.checks=List.copyOf(checks);}
    public void validate(Elevator elevator,int floor){for(RequestCheck check:checks)check.validate(elevator,floor);}
}