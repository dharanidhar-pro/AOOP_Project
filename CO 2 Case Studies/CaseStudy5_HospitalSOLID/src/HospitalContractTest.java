package case5;

/** Dependency-free tests for service contracts and replaceable strategies. */
public final class HospitalContractTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        PatientRepository repository = new InMemoryPatientRepository();
        PatientRegistrationService registration = new PatientRegistrationService(repository);
        Patient patient = registration.register("P-100", "Aarav");
        check(repository.findById("P-100").isPresent(), "patient was not persisted");
        check(patient.getName().equals("Aarav"), "patient details changed");

        BillingService cashBilling = new BillingService(new CashPayment());
        BillingService cardBilling = new BillingService(new CardPayment());
        check(cashBilling.settleBill(15_000).startsWith("CASH-"), "cash strategy failed");
        check(cardBilling.settleBill(15_000).startsWith("CARD-"), "card strategy failed");

        DiagnosticService diagnostic = DiagnosticServiceFactory.create("blood");
        check(diagnostic.performTest("P-100").contains("P-100"), "diagnostic service failed");

        final boolean[] notified = { false };
        AppointmentNotifier notifier = new AppointmentNotifier();
        notifier.subscribe((patientId, appointmentId) -> notified[0] = true);
        new AppointmentService(notifier).schedule("P-100");
        check(notified[0], "observer was not notified");

        System.out.println("All hospital SOLID/design-pattern tests passed.");
    }
}
