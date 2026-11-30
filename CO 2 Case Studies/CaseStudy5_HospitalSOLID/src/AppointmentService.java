package case5;

import java.util.UUID;

/** Appointment scheduling publishes an event without depending on notification details. */
public final class AppointmentService {
    private final AppointmentNotifier notifier;

    public AppointmentService(AppointmentNotifier notifier) {
        if (notifier == null) throw new IllegalArgumentException("Notifier is required");
        this.notifier = notifier;
    }

    public String schedule(String patientId) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID required");
        String appointmentId = "APT-" + UUID.randomUUID();
        notifier.notifyScheduled(patientId, appointmentId);
        return appointmentId;
    }
}
