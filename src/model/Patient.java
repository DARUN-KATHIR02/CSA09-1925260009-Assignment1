package model;

import java.util.Objects;

public abstract class Patient implements QueueEligible, Notifiable {
    private final String patientId;
    private final String name;
    private final int age;
    private final boolean subsidyEligible;

    protected Patient(String patientId, String name, int age, boolean subsidyEligible) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID cannot be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name cannot be blank");
        if (age < 0 || age > 125) throw new IllegalArgumentException("Age must be between 0 and 125");
        this.patientId = patientId.trim();
        this.name = name.trim();
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }
    public abstract String getCategory();
    @Override public void sendNotification(String message) {
        System.out.println(Notifiable.format(getName() + ": " + message));
    }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Patient p)) return false;
        return patientId.equals(p.patientId);
    }
    @Override public int hashCode() { return Objects.hash(patientId); }
}