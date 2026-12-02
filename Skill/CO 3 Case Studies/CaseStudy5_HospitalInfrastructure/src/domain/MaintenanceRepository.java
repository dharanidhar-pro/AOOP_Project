package case5.domain;
import java.util.*;
public interface MaintenanceRepository { void save(MaintenanceRequest request); List<MaintenanceRequest> findAll(); }
