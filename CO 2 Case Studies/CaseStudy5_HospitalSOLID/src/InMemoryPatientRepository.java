package case5;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** In-memory adapter for this practical exercise; replaceable by a database adapter. */
public final class InMemoryPatientRepository implements PatientRepository {
    private final Map<String, Patient> patients = new HashMap<>();

    public void save(Patient patient) {
        if (patient == null) throw new IllegalArgumentException("Patient is required");
        patients.put(patient.getPatientId(), patient);
    }

    public Optional<Patient> findById(String patientId) {
        return Optional.ofNullable(patients.get(patientId));
    }
}
