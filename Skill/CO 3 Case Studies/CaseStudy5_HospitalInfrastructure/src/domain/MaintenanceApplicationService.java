package case5.domain;
import case5.validation.DomainService;
@DomainService
public final class MaintenanceApplicationService {
    private final MaintenanceService service;
    public MaintenanceApplicationService(MaintenanceService service){this.service=service;}
    public MaintenanceRequest report(String id,String equipment,String reporter){return service.report(id,equipment,reporter);}
}