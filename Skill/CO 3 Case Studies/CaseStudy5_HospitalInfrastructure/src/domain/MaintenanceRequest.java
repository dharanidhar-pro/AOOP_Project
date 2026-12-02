package case5.domain;
public final class MaintenanceRequest {
    public enum Status { OPEN, ASSIGNED, COMPLETED }
    private final String id,equipment,reportedBy;
    private Status status=Status.OPEN;
    public MaintenanceRequest(String id,String equipment,String reportedBy){
        if(id==null||id.isBlank()||equipment==null||equipment.isBlank())throw new IllegalArgumentException("Request ID and equipment required");
        this.id=id;this.equipment=equipment;this.reportedBy=reportedBy;
    }
    public void assign(){if(status!=Status.OPEN)throw new IllegalStateException("Only OPEN requests can be assigned");status=Status.ASSIGNED;}
    public void complete(){if(status!=Status.ASSIGNED)throw new IllegalStateException("Only ASSIGNED requests can be completed");status=Status.COMPLETED;}
    public Status status(){return status;}
    public String description(){return id+" | "+equipment+" | reported by "+reportedBy+" | "+status;}
}