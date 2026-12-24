package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialization;
    private final BigDecimal consultationFee;
    private final Map<LocalDate, Set<LocalTime>> availableSlots = new HashMap<>();

    public Doctor(String id, String name, String specialization, BigDecimal fee) {
        if (id == null || id.isBlank() || name == null || name.isBlank() ||
            specialization == null || specialization.isBlank()) throw new IllegalArgumentException("Doctor fields are required");
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.doctorId = id; this.name = name; this.specialization = specialization; this.consultationFee = fee;
    }
    public void addAvailableSlot(LocalDate date, LocalTime time) {
        Objects.requireNonNull(date); Objects.requireNonNull(time);
        availableSlots.computeIfAbsent(date, d -> new TreeSet<>()).add(time);
    }
    public boolean hasSlot(LocalDate date, LocalTime time) {
        return availableSlots.getOrDefault(date, Collections.emptySet()).contains(time);
    }
    public boolean reserveSlot(LocalDate date, LocalTime time) {
        Set<LocalTime> slots = availableSlots.get(date);
        return slots != null && slots.remove(time);
    }
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public BigDecimal getConsultationFee() { return consultationFee; }
}