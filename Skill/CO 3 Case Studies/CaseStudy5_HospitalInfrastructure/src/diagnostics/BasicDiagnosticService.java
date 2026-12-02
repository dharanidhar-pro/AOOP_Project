package case5.diagnostics;
import case5.ports.*;
public final class BasicDiagnosticService implements DiagnosticService {
    private final DiagnosticGateway gateway;
    public BasicDiagnosticService(DiagnosticGateway gateway){this.gateway=gateway;}
    public DiagnosticReport diagnose(String equipmentId){return gateway.runDiagnostics(equipmentId);}
}