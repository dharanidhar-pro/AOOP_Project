package case5;

import java.util.Optional;

/** Persistence abstraction used by application services. */
public interface PatientRepository {
    void save(Patient patient);
    Optional<Patient> findById(String patientId);
}
