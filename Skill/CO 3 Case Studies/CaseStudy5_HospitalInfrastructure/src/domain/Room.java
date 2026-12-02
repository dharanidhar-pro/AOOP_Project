package case5.domain;
public final class Room implements FacilityComponent {
    private final String name;
    public Room(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Room name required");this.name=name;}
    public String name(){return name;}
    public int roomCount(){return 1;}
    public void print(String indent){System.out.println(indent+"- Room: "+name);}
}