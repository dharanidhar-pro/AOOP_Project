package case5;

public final class BloodTestService implements DiagnosticService {
    public String performTest(String patientId) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID required");
        return "Blood test requested for " + patientId;
    }
    public String getServiceName() { return "Blood Test"; }
}
