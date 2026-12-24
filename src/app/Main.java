package app;

import model.*;
import service.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService();
        Doctor doctor = new Doctor("D01", "Dr. Meena", "General Medicine", new BigDecimal("500.00"));
        LocalDate visitDate = LocalDate.now().plusDays(1);
        doctor.addAvailableSlot(visitDate, LocalTime.of(10, 0));
        doctor.addAvailableSlot(visitDate, LocalTime.of(10, 30));
        centre.addDoctor(doctor);

        Patient walkIn = new WalkInPatient("P001", "Arun", 35);
        Patient senior = new AppointmentPatient("P002", "Lakshmi", 68, "REF-02", true);
        Patient emergency = new EmergencyPatient("P003", "Kumar", 42, "Urgent assessment");
        centre.registerPatient(walkIn);
        centre.registerPatient(senior);
        centre.registerPatient(emergency);

        Appointment appointment = centre.bookAppointment("P002", "D01", visitDate,
            LocalTime.of(10, 0), Appointment.Mode.IN_PERSON);
        System.out.println("Appointment " + appointment.getAppointmentId() + " booked; token " + appointment.getTokenNumber());

        centre.addToWaitingQueue("P001");
        centre.addToWaitingQueue("P002");
        centre.addToWaitingQueue("P003");
        System.out.println("\nWaiting queue call order:");
        Patient next;
        while ((next = centre.callNextPatient()) != null)
            System.out.println(next.getName() + " (" + next.getCategory() + "), priority=" + next.calculatePriority());

        FeePolicy policy = new SubsidisedFeePolicy(new BigDecimal("0.25"));
        Bill bill = centre.generateBill("P002", "D01", true, policy);
        System.out.println("\nBill: " + bill.getBillId());
        System.out.println("Gross: Rs. " + bill.getGrossAmount());
        System.out.println("Discount: Rs. " + bill.getDiscount());
        System.out.println("Amount due: Rs. " + bill.getAmountDue());

        System.out.println("\nDaily summary");
        System.out.println("Registered patients: " + centre.getRegisteredPatientCount());
        System.out.println("Appointments booked: " + centre.getAppointmentCount());
        System.out.println("Patients waiting: " + centre.getWaitingCount());
    }
}