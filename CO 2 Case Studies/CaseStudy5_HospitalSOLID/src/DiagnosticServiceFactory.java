package case5;

/** Factory centralizes diagnostic service creation. */
public final class DiagnosticServiceFactory {
    private DiagnosticServiceFactory() { }

    public static DiagnosticService create(String type) {
        if (type == null) throw new IllegalArgumentException("Diagnostic type is required");
        return switch (type.toLowerCase()) {
            case "blood" -> new BloodTestService();
            case "imaging" -> new ImagingService();
            default -> throw new IllegalArgumentException("Unknown diagnostic type: " + type);
        };
    }
}
