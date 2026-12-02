package case5.domain;
import java.util.*;
/** Composite node: hospital, building, ward or department. */
public final class FacilityGroup implements FacilityComponent {
    private final String name; private final List<FacilityComponent> children=new ArrayList<>();
    public FacilityGroup(String name){this.name=Objects.requireNonNull(name);}
    public void add(FacilityComponent component){children.add(Objects.requireNonNull(component));}
    public String name(){return name;}
    public int roomCount(){return children.stream().mapToInt(FacilityComponent::roomCount).sum();}
    public void print(String indent){System.out.println(indent+"+ "+name);for(var child:children)child.print(indent+"  ");}
}