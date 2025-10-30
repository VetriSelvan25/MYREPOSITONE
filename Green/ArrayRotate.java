import java.util.Scanner;

public class ArrayRotate {
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       int n =sc.nextInt();
       int arr[] = new int[n];
       int rot =sc.nextInt();
       int i ,j,first;
       for ( i = 0; i < n; i++) {
           arr[i]=sc.nextInt();
       }
       for(i =0;i<rot;i++)
       {
        first = arr[n-1];
        for(j=n-1;j>0;j--){
            arr[j]=arr[j-1];
        }
        arr[0]=first;
       }
       for(i = 0;i<n;i++){
        System.out.print(arr[i]+" ");
       }
   } 
}
