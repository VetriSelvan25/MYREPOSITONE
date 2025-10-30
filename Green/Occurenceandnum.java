
import java.util.Scanner;
public class Occurenceandnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n] ;
        boolean [] passed = new boolean [n];
        int count = 0;
        for (int i = 0;i<n;i++)
        {
            arr[i] = sc.nextInt();                  //1,2,1,2,3,4,5,2
        }
        for(int i = 0; i<n;i++)
        {
            if(passed[i])
            continue;
            count=1;
            for(int j =i+1;j<n;j++)
            {
                if(arr[i]==arr[j]){
                    passed[j]=true;
                    count++;
                }
            }
            System.out.println(arr[i]+"-"+count+" Occurence");
        }
    }
}
