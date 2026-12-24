package service;

import model.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

public class HealthCentreService {
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final Map<String, Doctor> doctors = new LinkedHashMap<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final PriorityQueue<Patient> waitingQueue = new PriorityQueue<>(
        Comparator.comparingInt(Patient::calculatePriority).reversed()
            .thenComparing(Patient::getPatientId));
    private int nextToken = 1;
    private int nextAppointment = 1;
    private int nextBill = 1;

    public void registerPatient(Patient patient) {
        Objects.requireNonNull(patient);
        if (patients.putIfAbsent(patient.getPatientId(), patient) != null)
            throw new IllegalArgumentException("Patient ID already registered: " + patient.getPatientId());
    }
    public void addDoctor(Doctor doctor) {
        Objects.requireNonNull(doctor);
        if (doctors.putIfAbsent(doctor.getDoctorId(), doctor) != null)
            throw new IllegalArgumentException("Doctor ID already registered");
    }
    public int issueToken(Patient patient) {
        if (!patients.containsKey(patient.getPatientId())) throw new IllegalArgumentException("Register patient first");
        return nextToken++;
    }
    public Appointment bookAppointment(String patientId, String doctorId, LocalDate date,
            LocalTime time, Appointment.Mode mode) {
        Patient patient = requirePatient(patientId);
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) throw new IllegalArgumentException("Doctor not found");
        if (date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Appointment date is in the past");
        boolean conflict = appointments.stream().anyMatch(a -> a.getDoctor().getDoctorId().equals(doctorId)
            && a.getDate().equals(date) && a.getTime().equals(time));
        if (conflict) throw new IllegalArgumentException("Doctor already has an appointment at this time");
        if (!doctor.reserveSlot(date, time)) throw new IllegalArgumentException("Requested slot is unavailable");
        int token = issueToken(patient);
        Appointment appointment = new Appointment("A" + nextAppointment++, patient, doctor, date, time, mode, token);
        appointments.add(appointment);
        return appointment;
    }
    public void addToWaitingQueue(String patientId) { waitingQueue.offer(requirePatient(patientId)); }
    public Patient callNextPatient() { return waitingQueue.poll(); }
    public Bill generateBill(String patientId, String doctorId, boolean teleconsultation, FeePolicy policy) {
        Patient patient = requirePatient(patientId);
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) throw new IllegalArgumentException("Doctor not found");
        BigDecimal gross = doctor.getConsultationFee();
        BigDecimal payable = policy.calculate(gross, patient, teleconsultation);
        BigDecimal discount = gross.subtract(payable);
        return new Bill("B" + nextBill++, patient, gross, discount);
    }
    private Patient requirePatient(String id) {
        Patient p = patients.get(id);
        if (p == null) throw new IllegalArgumentException("Patient not found: " + id);
        return p;
    }
    public int getRegisteredPatientCount() { return patients.size(); }
    public int getAppointmentCount() { return appointments.size(); }
    public int getWaitingCount() { return waitingQueue.size(); }
    public Collection<Patient> getPatients() { return Collections.unmodifiableCollection(patients.values()); }
    public List<Appointment> getAppointments() { return Collections.unmodifiableList(appointments); }
}