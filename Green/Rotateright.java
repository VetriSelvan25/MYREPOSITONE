import java.util.Scanner;

public class Rotateright {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i= 0 ; i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int r = sc.nextInt();
        r= r%n;      //2%10=2
        for(int j = 0;j<n;j++)
        {
          //int index=(n-r+j)%n;//for right rotation
          int index1 = (j+r)%n; // for left rotation
        //  System.out.print(arr[index]+ " ");
         System.out.print(arr[index1]+" ");
        }
    }
} 
