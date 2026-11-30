package case5;

import java.util.ArrayList;
import java.util.List;

/** Observer publisher: listeners can be added without changing scheduling logic. */
public final class AppointmentNotifier {
    private final List<AppointmentListener> listeners = new ArrayList<>();

    public void subscribe(AppointmentListener listener) {
        if (listener == null) throw new IllegalArgumentException("Listener is required");
        listeners.add(listener);
    }

    public void notifyScheduled(String patientId, String appointmentId) {
        for (AppointmentListener listener : List.copyOf(listeners)) {
            listener.onAppointmentScheduled(patientId, appointmentId);
        }
    }
}
