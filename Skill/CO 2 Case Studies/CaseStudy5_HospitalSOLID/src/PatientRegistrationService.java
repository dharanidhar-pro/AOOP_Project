package case5;

/** SRP: this class coordinates patient registration only. */
public final class PatientRegistrationService {
    private final PatientRepository repository;

    public PatientRegistrationService(PatientRepository repository) {
        if (repository == null) throw new IllegalArgumentException("Repository is required");
        this.repository = repository;
    }

    public Patient register(String id, String name) {
        if (repository.findById(id).isPresent()) {
            throw new IllegalStateException("Patient already registered: " + id);
        }
        Patient patient = new Patient(id, name);
        repository.save(patient);
        return patient;
    }
}
