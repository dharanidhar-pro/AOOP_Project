package case5.adapters;
import case5.domain.*;
import java.util.*;
public final class InMemoryMaintenanceRepository implements MaintenanceRepository {
    private final List<MaintenanceRequest> requests=new ArrayList<>();
    public void save(MaintenanceRequest request){requests.add(request);}
    public List<MaintenanceRequest> findAll(){return List.copyOf(requests);}
}