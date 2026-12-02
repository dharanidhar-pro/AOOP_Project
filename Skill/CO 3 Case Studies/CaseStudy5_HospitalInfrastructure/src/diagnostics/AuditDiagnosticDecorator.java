package case5.diagnostics;
import case5.ports.DiagnosticReport;
public final class AuditDiagnosticDecorator extends DiagnosticDecorator {
    public AuditDiagnosticDecorator(DiagnosticService next){super(next);}
    public DiagnosticReport diagnose(String id){
        System.out.println("AUDIT: diagnostic started for "+id);
        DiagnosticReport report=next.diagnose(id);
        System.out.println("AUDIT: diagnostic completed for "+id);
        return report;
    }
}