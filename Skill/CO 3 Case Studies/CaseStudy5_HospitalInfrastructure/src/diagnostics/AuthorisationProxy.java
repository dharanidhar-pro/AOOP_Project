package case5.diagnostics;
import case5.ports.DiagnosticReport;
public final class AuthorisationProxy implements DiagnosticService {
    private final DiagnosticService target; private final boolean authorised;
    public AuthorisationProxy(DiagnosticService target,boolean authorised){this.target=target;this.authorised=authorised;}
    public DiagnosticReport diagnose(String id){
        if(!authorised)throw new SecurityException("User is not authorised to run diagnostics");
        if(id==null||id.isBlank())throw new IllegalArgumentException("Equipment ID required");
        return target.diagnose(id);
    }
}