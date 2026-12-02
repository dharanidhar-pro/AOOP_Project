package case5.diagnostics;
import case5.ports.DiagnosticReport;
public abstract class DiagnosticDecorator implements DiagnosticService {
    protected final DiagnosticService next;
    protected DiagnosticDecorator(DiagnosticService next){this.next=next;}
}