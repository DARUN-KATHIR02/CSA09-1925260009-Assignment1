class Patient {
    private final String id,name;
    Patient(String id,String name){this.id=id;this.name=name;}
    public String getName(){return name;}
    public int calculatePriority(){return 0;}
    public boolean equals(Object o){
        if(this==o)return true;
        if(!(o instanceof Patient))return false;
        return id.equals(((Patient)o).id);
    }
    public int hashCode(){return id.hashCode();}
}
class SeniorPatient extends Patient {
    SeniorPatient(String id,String name){super(id,name);}
    @Override public int calculatePriority(){return 3;}
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String id,String name){super(id,name);}
    @Override public int calculatePriority(){return 100;}
}
public class Main {
    static void printPriority(Patient p){System.out.println(p.getName()+" => "+p.calculatePriority());}
    static void printPriority(Patient p,String prefix){System.out.println(prefix+p.getName()+" => "+p.calculatePriority());}
    public static void main(String[] args) {
        Patient[] list={new SeniorPatient("P1","Latha"),new EmergencyPatient("P2","Ravi")};
        for(Patient p:list) printPriority(p);
        printPriority(list[0],"Patient: ");
        System.out.println("Dynamic dispatch calls EmergencyPatient.calculatePriority() for the second object.");
        System.out.println("equals/hashCode use patient ID as logical identity.");
    }
}