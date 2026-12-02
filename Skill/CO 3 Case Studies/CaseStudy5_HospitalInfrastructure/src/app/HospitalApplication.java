package case5.app;
import case5.adapters.*;
import case5.domain.*;
import case5.diagnostics.*;
import case5.validation.*;
public final class HospitalApplication {
    public static void main(String[] args){
        var repository=new InMemoryMaintenanceRepository();
        var maintenance=new MaintenanceService(repository);
        var applicationService=new MaintenanceApplicationService(maintenance);
        var request=applicationService.report("MR-101","MRI Scanner","Biomedical Team");
        maintenance.assign("MR-101");maintenance.complete("MR-101");
        System.out.println("MAINTENANCE: "+request.description());
        FacilityGroup hospital=new FacilityGroup("Central Hospital");
        FacilityGroup ward=new FacilityGroup("Cardiology Ward");
        ward.add(new Room("Room 101"));ward.add(new Room("Room 102"));hospital.add(ward);
        hospital.print("");System.out.println("TOTAL ROOMS: "+hospital.roomCount());
        DiagnosticService diagnostic=new AuditDiagnosticDecorator(new AuthorisationProxy(
                new BasicDiagnosticService(new DiagnosticLabAdapter(new ExternalDiagnosticLab())),true));
        System.out.println("DIAGNOSTIC: "+diagnostic.diagnose("MRI-77"));
        DesignRuleValidator.requireDomainService(MaintenanceApplicationService.class);
        System.out.println("DESIGN RULE: @DomainService validation passed");
    }
}