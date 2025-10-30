import java.util.Scanner;
public class zerotrail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int [n];
        int[] brr = new int[n];
        int p =0;
        for (int i = 0; i< n; i++) {
            arr[i] = sc.nextInt();
            }
        for(int i = 0;i<n;i++){
            if(arr[i]!=0){
                brr[p++] = arr[i];
            }
            else if(arr[i]==0){
                continue;
            }
        }    
        for(int i = 0;i<n;i++)
        {
            System.out.print(brr[i] + " ");
        }
    }
    
}
