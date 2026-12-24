class CentreCounter {
    private static int registeredPatients=0;
    private static int nextToken=1;
    private final String branchName;
    CentreCounter(String branchName){this.branchName=branchName;}
    int registerPatient(){registeredPatients++; return nextToken++;}
    static int getRegisteredPatients(){return registeredPatients;}
    String getBranchName(){return branchName;}
}
public class Main {
    public static void main(String[] args) {
        CentreCounter north=new CentreCounter("North");
        CentreCounter south=new CentreCounter("South");
        System.out.println(north.getBranchName()+" token="+north.registerPatient());
        System.out.println(south.getBranchName()+" token="+south.registerPatient());
        System.out.println("Total registered in this JVM="+CentreCounter.getRegisteredPatients());
        System.out.println("Limitation: static counters are shared in one JVM, not safely coordinated across servers.");
    }
}