import java.util.Scanner;
public class Sumofrange {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        int i = sc.nextInt();
        int j = sc.nextInt();
        int sum = 0;
        if(i>=0 && j<=9999)
        {
            if(i!=j){
            for(int a = i ;a<=j;a++)
            {
                sum = sum+a;
            }
            System.out.println(sum);
        }
        else{
            System.out.println("Invalid input");
        }}
        else{
            System.out.println("Invalid input");
        }
    }
    
}
