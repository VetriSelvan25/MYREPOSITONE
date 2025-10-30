
import java.util.*;

public class Employee {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int marks=sc.nextInt();
        sc.close();
        if(marks>=30 && marks<=100){
        if(marks>=81 && marks<=100)
        {
            System.out.println("A");
        }
        else if(marks>=61 && marks <= 80){
            System.out.println("B");
        }
        else if (marks >=51 && marks<=60){
            System.out.println("C");
        }
        else
       {
            System.out.println("D");
        }
    }
}
}