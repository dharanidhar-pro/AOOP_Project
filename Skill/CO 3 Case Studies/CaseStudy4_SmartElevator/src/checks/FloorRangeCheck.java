package case4.checks;
import case4.domain.Elevator;
public final class FloorRangeCheck implements RequestCheck {
    private final int min,max;
    public FloorRangeCheck(int min,int max){this.min=min;this.max=max;}
    public void validate(Elevator elevator,int floor){if(floor<min||floor>max)throw new IllegalArgumentException("Floor outside building range");}
}