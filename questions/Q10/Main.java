import java.math.BigDecimal;
import java.time.*;
import java.util.*;

class Patient {
    final String id,name,type; final int priority; final boolean subsidyEligible;
    Patient(String id,String name,String type,int priority,boolean eligible){
        this.id=id;this.name=name;this.type=type;this.priority=priority;this.subsidyEligible=eligible;
    }
}
class Doctor {
    final String id,name; final BigDecimal fee;
    final Set<LocalDateTime> available=new HashSet<>();
    Doctor(String id,String name,BigDecimal fee){this.id=id;this.name=name;this.fee=fee;}
}
class Booking {
    final Patient patient;final Doctor doctor;final LocalDateTime slot;final int token;final boolean tele;
    Booking(Patient p,Doctor d,LocalDateTime s,int t,boolean tele){patient=p;doctor=d;slot=s;token=t;this.tele=tele;}
}
public class Main {
    static int nextToken=1;
    static Booking book(Patient p,Doctor d,LocalDateTime slot,boolean tele){
        if(!d.available.remove(slot))throw new IllegalArgumentException("Slot unavailable or already booked");
        return new Booking(p,d,slot,nextToken++,tele);
    }
    static BigDecimal bill(Booking b){
        BigDecimal amount=b.doctor.fee;
        if(b.tele)amount=amount.multiply(new BigDecimal("0.80"));
        if(b.patient.subsidyEligible)amount=amount.multiply(new BigDecimal("0.75"));
        return amount.setScale(2,java.math.RoundingMode.HALF_UP);
    }
    public static void main(String[] args) {
        Doctor d=new Doctor("D1","Dr. Meena",new BigDecimal("500.00"));
        LocalDateTime slot=LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        d.available.add(slot);
        Patient patient=new Patient("P1","Lakshmi","APPOINTMENT",3,true);
        Booking booking=book(patient,d,slot,true);
        System.out.println("Patient registered: "+patient.id+" "+patient.name);
        System.out.println("Appointment token: "+booking.token+" at "+booking.slot);
        System.out.println("Mode: "+(booking.tele?"TELECONSULTATION":"IN_PERSON"));
        System.out.println("Bill amount: Rs."+bill(booking));
        PriorityQueue<Patient> queue=new PriorityQueue<>((a,b)->Integer.compare(b.priority,a.priority));
        queue.add(new Patient("P2","Walk-in","WALK_IN",1,false));
        queue.add(new Patient("P3","Emergency","EMERGENCY",100,false));
        while(!queue.isEmpty())System.out.println("Queue call: "+queue.poll().name);
        System.out.println("Daily summary: 1 patient, 1 appointment.");
    }
}