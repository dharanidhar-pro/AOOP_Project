package case5;

public final class ConsoleAppointmentListener implements AppointmentListener {
    public void onAppointmentScheduled(String patientId, String appointmentId) {
        System.out.println("Notification: appointment " + appointmentId
                + " scheduled for patient " + patientId);
    }
}
