import java.math.BigDecimal;
import java.time.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] doctorIds = {"D01","D02"};
        String[][] slots = {{"09:00","09:30","10:00"},{"10:00","10:30"}};
        String[][] waitingLists = {{"P01","P03"},{"P02"}};
        int age = Integer.parseInt("65");
        LocalDate date = LocalDate.parse("2026-12-25");
        LocalTime time = LocalTime.parse("09:30");
        BigDecimal fee = new BigDecimal("450.00");
        boolean paid = false;
        System.out.println("Doctor IDs: "+Arrays.toString(doctorIds));
        for(int i=0;i<doctorIds.length;i++) {
            System.out.println(doctorIds[i]+" slots="+Arrays.toString(slots[i]));
            System.out.println(doctorIds[i]+" waiting="+Arrays.toString(waitingLists[i]));
        }
        System.out.println("Age="+age+", date="+date+", time="+time);
        System.out.println("Fee=Rs."+fee+", paid="+paid);
        if(age<0 || age>125) throw new IllegalArgumentException("Invalid age");
    }
}