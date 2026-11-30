package case5;

public final class ImagingService implements DiagnosticService {
    public String performTest(String patientId) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID required");
        return "Imaging scan requested for " + patientId;
    }
    public String getServiceName() { return "Imaging"; }
}
