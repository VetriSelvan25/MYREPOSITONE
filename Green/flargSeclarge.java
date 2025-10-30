import java.util.Scanner;
public class flargSeclarge {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr = new int[a];
        int i,j,temp=0;
        for(i=0;i<a;i++){
            arr[i] = sc.nextInt();
        }
        int min = arr[0];
        int[] nmin =new int[a];
        nmin[0] = arr[0];
        int max = arr[1];
        int p =0;
        for(i =0 ;i<a;i++)
        {
            temp = 0;
            {
                for(j=0;j<a;j++){
                    if(arr[i]>max)
                    {
                      //  nmin[0] = min;
                    min  =max;
                    max= arr[i];
                    }
                }
            }
        }
         for(i =0 ;i<a;i++)
        {
            temp = 0;
            {
                for(j=i;j<a;j++){
                    if(arr[i]!=arr[j])
                    {
                     // temp = arr[i];
                      //rr[i]= arr[j];
                     // arr[j]= temp;
                    brr[p++]= arr[i];
                    }
                }
            }
        }
        System.out.println(max);
         System.out.println(min);
          System.out.println(nmin);
    }
}
