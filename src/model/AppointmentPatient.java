package model;
public class AppointmentPatient extends Patient {
    private final String appointmentReference;
    public AppointmentPatient(String id, String name, int age, String reference) {
        super(id, name, age, false);
        if (reference == null || reference.isBlank()) throw new IllegalArgumentException("Appointment reference is required");
        this.appointmentReference = reference;
    }
    public AppointmentPatient(String id, String name, int age, String reference, boolean subsidyEligible) {
        super(id, name, age, subsidyEligible);
        if (reference == null || reference.isBlank()) throw new IllegalArgumentException("Appointment reference is required");
        this.appointmentReference = reference;
    }
    public String getAppointmentReference() { return appointmentReference; }
    @Override public String getCategory() { return "APPOINTMENT"; }
    @Override public int calculatePriority() { return getAge() >= 60 ? 3 : 2; }
}