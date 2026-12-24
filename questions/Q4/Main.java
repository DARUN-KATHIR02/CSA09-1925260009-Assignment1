import java.math.BigDecimal;
import java.time.*;
class Patient {
    private final String id, name;
    Patient(String id,String name) {
        this.id=id; this.name=name;
    }
    public String getId(){return id;}
    public String getName(){return name;}
}
class Doctor {
    private final String id,name,specialization;
    private final BigDecimal fee;
    Doctor(String id,String name,String specialization,BigDecimal fee) {
        this.id=id; this.name=name; this.specialization=specialization; this.fee=fee;
    }
    public BigDecimal getFee(){return fee;}
}
class Appointment {
    private final Patient patient; private final Doctor doctor;
    private final LocalDate date; private final LocalTime time;
    Appointment(Patient patient,Doctor doctor,LocalDate date,LocalTime time) {
        this.patient=patient; this.doctor=doctor; this.date=date; this.time=time;
    }
    public void display(){System.out.println(patient.getName()+" with "+doctor.getFee()+" on "+date+" "+time);}
}
class Bill {
    private final BigDecimal amount;
    Bill(BigDecimal amount){this.amount=amount;}
    public BigDecimal getAmount(){return amount;}
}
public class Main {
    public static void main(String[] args) {
        Patient p=new Patient("P1","Arun");
        Doctor d=new Doctor("D1","Dr. Rao","General Medicine",new BigDecimal("400.00"));
        Appointment a=new Appointment(p,d,LocalDate.now().plusDays(1),LocalTime.of(10,0));
        Bill b=new Bill(d.getFee());
        a.display(); System.out.println("Bill amount: Rs."+b.getAmount());
    }
}