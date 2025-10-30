import java.util.Scanner;

public class Cab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num =sc.nextInt();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int[] arr= new int[num];
         int[] brr = new int[num];
         int p=0,count=0;
        for(int i =0;i<num;i++){
                arr[i] = sc.nextInt();
        }
          for(int i =0;i<num;i++){
        if(arr[i]>=a && arr[i]<=b)
        {
            brr[p++]=arr[i];
            count++;
        }}
          for(int i =0;i<count;i++){
            System.out.print(brr[i] +" ");}
    }
}
