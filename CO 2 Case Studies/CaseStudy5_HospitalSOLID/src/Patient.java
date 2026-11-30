package case5;

/** Domain entity representing a registered patient. */
public final class Patient {
    private final String patientId;
    private final String name;

    public Patient(String patientId, String name) {
        if (patientId == null || patientId.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient ID and name are required");
        }
        this.patientId = patientId;
        this.name = name;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
}
