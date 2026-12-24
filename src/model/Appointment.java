package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Appointment {
    public enum Mode { IN_PERSON, TELECONSULTATION }
    private final String appointmentId;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDate date;
    private final LocalTime time;
    private final Mode mode;
    private final int tokenNumber;

    public Appointment(String id, Patient patient, Doctor doctor, LocalDate date, LocalTime time, Mode mode, int token) {
        if (id == null || id.isBlank() || token <= 0) throw new IllegalArgumentException("Valid appointment ID and token are required");
        this.appointmentId = id; this.patient = Objects.requireNonNull(patient);
        this.doctor = Objects.requireNonNull(doctor); this.date = Objects.requireNonNull(date);
        this.time = Objects.requireNonNull(time); this.mode = Objects.requireNonNull(mode); this.tokenNumber = token;
    }
    public String getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public Mode getMode() { return mode; }
    public int getTokenNumber() { return tokenNumber; }
}