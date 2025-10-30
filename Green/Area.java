import java.util.*;
public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a1= sc.nextInt();
       float b1 = sc.nextInt();
        float a2 = sc.nextInt();
        float b2 = sc.nextInt();
        float area1=0f;
        area1=(a1*b1)/2;
        float area2=0f;
        area2=(a2*b2)/2;
        float result = 0f;
        result = (area1>area2)?area1:area2;
        System.out.printf("%.2f",result);
    }
}
