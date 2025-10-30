import java.util.Scanner;
public class SpecialDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        int m= sc.nextInt();
        int[] arr= new int[num];
        int count = 0;
        for(int i =0;i<num;i++)
        {
            arr[i]=sc.nextInt();
        }
         for(int i =0;i<num;i++)
        {
            if(arr[i]<0){
                continue;
            }
            else if (m%arr[i]==0){
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
