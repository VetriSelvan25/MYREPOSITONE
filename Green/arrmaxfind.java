import java.util.Scanner;
public class arrmaxfind {
public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int [] arr = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int max= arr[0];
    int sum=0,sumlow=0;
    for(int i =0;i<n;i++){              //1,2,3,4,5
        sum =0;
         for(int j =0;j<=i+1;j++)
        {
            sumlow = sumlow + arr[j];
        }
        for(int j =0;j<=i+1;j++)
        {
            sum = sum + arr[j];
        }
        
    }
}