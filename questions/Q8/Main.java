interface QueueEligible {
    int calculatePriority();
    default boolean isPriorityCase(){return calculatePriority()>1;}
}
interface Notifiable {
    void notifyPatient(String message);
    static String format(String text){return "[NOTICE] "+text;}
}
abstract class Patient implements QueueEligible,Notifiable {
    private final String name;
    Patient(String name){this.name=name;}
    public String getName(){return name;}
    public void notifyPatient(String message){System.out.println(Notifiable.format(name+": "+message));}
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String name){super(name);}
    public int calculatePriority(){return 100;}
}
public class Main {
    public static void main(String[] args) {
        Patient p=new EmergencyPatient("Kiran");
        System.out.println("Priority="+p.calculatePriority());
        System.out.println("Priority case="+p.isPriorityCase());
        p.notifyPatient("Please proceed to assessment.");
    }
}