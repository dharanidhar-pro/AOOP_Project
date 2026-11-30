package case5;

public final class HospitalManagementDemo {
    public static void main(String[] args) {
        PatientRepository repository = new InMemoryPatientRepository();
        PatientRegistrationService registration = new PatientRegistrationService(repository);
        Patient patient = registration.register("P-501", "Ananya");
        System.out.println("Registered patient: " + patient.getPatientId() + " - " + patient.getName());

        BillingService billing = new BillingService(new InsurancePayment());
        String receipt = billing.settleBill(25_000);
        System.out.println("Bill settled using " + billing.getPaymentMethod() + ": " + receipt);

        DiagnosticService diagnostic = DiagnosticServiceFactory.create("imaging");
        System.out.println(diagnostic.performTest(patient.getPatientId()));

        AppointmentNotifier notifier = new AppointmentNotifier();
        notifier.subscribe(new ConsoleAppointmentListener());
        AppointmentService appointments = new AppointmentService(notifier);
        System.out.println("Appointment ID: " + appointments.schedule(patient.getPatientId()));

        HospitalContractTest.main(args);
    }
}
