import java.util.*;

class QueuePatient {
    String id, name, type; int priority;
    QueuePatient(String id,String name,String type,int priority) {
        this.id=id; this.name=name; this.type=type; this.priority=priority;
    }
}
public class Main {
    static String allocateSlot(String[] slots, boolean[] booked) {
        for(int i=0;i<slots.length;i++) {
            if(booked[i]) continue;
            booked[i]=true;
            return slots[i];
        }
        return "NO_SLOT_AVAILABLE";
    }
    static QueuePatient selectNext(Queue<QueuePatient> queue) {
        if(queue.isEmpty()) return null;
        QueuePatient best=null;
        for(QueuePatient p:queue)
            if(best==null || p.priority>best.priority) best=p;
        queue.remove(best);
        return best;
    }
    public static void main(String[] args) {
        String[] slots={"09:00","09:30"}; boolean[] booked={true,false};
        System.out.println("Allocated slot: "+allocateSlot(slots,booked));
        Queue<QueuePatient> q=new LinkedList<>();
        q.add(new QueuePatient("P1","Ravi","Walk-in",1));
        q.add(new QueuePatient("P2","Meena","Emergency",100));
        q.add(new QueuePatient("P3","Kavi","Appointment",2));
        QueuePatient next;
        while((next=selectNext(q))!=null)
            System.out.println("Next: "+next.name+" priority="+next.priority);
    }
}