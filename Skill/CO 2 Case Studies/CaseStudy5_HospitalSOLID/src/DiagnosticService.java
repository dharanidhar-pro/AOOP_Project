package case5;

/** ISP: narrow contract for diagnostic services only. */
public interface DiagnosticService {
    String performTest(String patientId);
    String getServiceName();
}
