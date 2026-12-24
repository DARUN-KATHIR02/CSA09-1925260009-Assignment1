import java.util.*;

class PatientRecord {
    String id, name, category;
    PatientRecord(String id, String name, String category) {
        this.id=id; this.name=name; this.category=category;
    }
}
class DoctorRecord {
    String id, name, specialization;
    double fee;
    DoctorRecord(String id, String name, String specialization, double fee) {
        this.id=id; this.name=name; this.specialization=specialization; this.fee=fee;
    }
}
public class Main {
    public static void main(String[] args) {
        PatientRecord patient = new PatientRecord("P101","Anu","WALK_IN");
        DoctorRecord doctor = new DoctorRecord("D01","Dr. Kumar","General Medicine",400.0);
        System.out.println("Patient: "+patient.id+" "+patient.name+" "+patient.category);
        System.out.println("Doctor: "+doctor.id+" "+doctor.name+" "+doctor.specialization);
        System.out.println("Consultation fee: Rs."+doctor.fee);
        System.out.println("Business rule: a doctor cannot have two bookings in the same time slot.");
        System.out.println("Business rule: emergency patients receive the highest queue priority.");
    }
}