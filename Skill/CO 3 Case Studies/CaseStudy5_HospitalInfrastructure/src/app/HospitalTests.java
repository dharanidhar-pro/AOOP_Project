package case5.app;
import case5.adapters.*;
import case5.domain.*;
import case5.diagnostics.*;
import case5.validation.*;
public final class HospitalTests {
    public static void main(String[] args){
        var repo=new InMemoryMaintenanceRepository();var service=new MaintenanceService(repo);
        var request=service.report("T-1","Ventilator","ICU");service.assign("T-1");service.complete("T-1");
        check(request.status()==MaintenanceRequest.Status.COMPLETED,"maintenance lifecycle");
        var denied=new AuthorisationProxy(id->new case5.ports.DiagnosticReport(id,true,"ok"),false);
        boolean blocked=false;try{denied.diagnose("X");}catch(SecurityException e){blocked=true;}
        check(blocked,"proxy denies unauthorised diagnostic");
        DesignRuleValidator.requireDomainService(MaintenanceApplicationService.class);
        boolean rejected=false;try{DesignRuleValidator.requireDomainService(HospitalTests.class);}catch(IllegalStateException e){rejected=true;}
        check(rejected,"reflection validator rejects missing annotation");
        FacilityGroup group=new FacilityGroup("Ward");group.add(new Room("A"));group.add(new Room("B"));
        check(group.roomCount()==2,"Composite counts rooms");
        System.out.println("PASS 1: maintenance request lifecycle preserved");
        System.out.println("PASS 2: Proxy blocks unauthorised diagnostic");
        System.out.println("PASS 3: Reflection design rule detects annotation violation");
        System.out.println("PASS 4: Composite counts child rooms");
    }
    private static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
}