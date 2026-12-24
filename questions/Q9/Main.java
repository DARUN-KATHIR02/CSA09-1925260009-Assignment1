class Patient {
    private final String id;
    private String name;
    private int age;
    Patient(String id,String name,int age){
        if(id==null||id.isBlank())throw new IllegalArgumentException("ID cannot be blank");
        if(name==null||name.isBlank())throw new IllegalArgumentException("Name cannot be blank");
        this.id=id; this.name=name; setAge(age);
    }
    public String getId(){return id;}
    public String getName(){return name;}
    public int getAge(){return age;}
    public void setName(String name){
        if(name==null||name.isBlank())throw new IllegalArgumentException("Name cannot be blank");
        this.name=name;
    }
    public void setAge(int age){
        if(age<0||age>125)throw new IllegalArgumentException("Age must be 0-125");
        this.age=age;
    }
}
public class Main {
    public static void main(String[] args) {
        Patient p=new Patient("P101","Nila",25);
        System.out.println(p.getId()+" "+p.getName()+" age="+p.getAge());
        try{p.setAge(-4);}catch(IllegalArgumentException ex){System.out.println("Validation: "+ex.getMessage());}
        try{p.setName(" ");}catch(IllegalArgumentException ex){System.out.println("Validation: "+ex.getMessage());}
    }
}