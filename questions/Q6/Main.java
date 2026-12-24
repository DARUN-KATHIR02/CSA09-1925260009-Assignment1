abstract class Patient {
    private final String id,name;
    Patient(String id,String name){this.id=id;this.name=name;}
    public String getName(){return name;}
    public abstract int calculatePriority();
}
class WalkInPatient extends Patient {
    WalkInPatient(String id,String name){super(id,name);}
    public int calculatePriority(){return 1;}
}
class AppointmentPatient extends Patient {
    AppointmentPatient(String id,String name){super(id,name);}
    public int calculatePriority(){return 2;}
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String id,String name){super(id,name);}
    public int calculatePriority(){return 100;}
}
public class Main {
    public static void main(String[] args) {
        Patient[] patients={new WalkInPatient("P1","Asha"),
            new AppointmentPatient("P2","Bala"),new EmergencyPatient("P3","Charan")};
        for(Patient p:patients)
            System.out.println(p.getName()+" priority="+p.calculatePriority());
    }
}