package case5;

/** Observer role for components interested in appointment events. */
public interface AppointmentListener {
    void onAppointmentScheduled(String patientId, String appointmentId);
}
