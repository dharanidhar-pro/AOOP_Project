package case5.domain;
import java.util.*;
/** Focused domain service; does not manage facilities, diagnostics or notifications. */
public final class MaintenanceService {
    private final MaintenanceRepository repository;
    public MaintenanceService(MaintenanceRepository repository){this.repository=repository;}
    public MaintenanceRequest report(String id,String equipment,String reporter){
        MaintenanceRequest request=new MaintenanceRequest(id,equipment,reporter);repository.save(request);return request;
    }
    public void assign(String id){find(id).assign();}
    public void complete(String id){find(id).complete();}
    private MaintenanceRequest find(String id){return repository.findAll().stream().filter(r->r.description().startsWith(id+" |")).findFirst().orElseThrow();}
}