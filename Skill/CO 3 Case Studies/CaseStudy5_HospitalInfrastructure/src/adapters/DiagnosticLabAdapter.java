package case5.adapters;
import case5.ports.*;
public final class DiagnosticLabAdapter implements DiagnosticGateway {
    private final ExternalDiagnosticLab lab;
    public DiagnosticLabAdapter(ExternalDiagnosticLab lab){this.lab=lab;}
    public DiagnosticReport runDiagnostics(String equipmentId){
        String response=lab.inspectDevice(equipmentId);
        return new DiagnosticReport(equipmentId,response.startsWith("OK"),response);
    }
}