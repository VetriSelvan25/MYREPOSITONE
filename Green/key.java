import java.util.Scanner;
public class Key{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int i,j;
        int temp= 0;
        int[] arr= new int[4];
        for(i=0;i<3;i++)
        {
            arr[i]= sc.nextInt();
        }
        int [] rem1 = new int[4];
        int [] rem2 = new int[4];
        int [] rem3 = new int[4];
        int [] rem4 = new int[4];
        while (arr[0]>0 || arr[1]==0 || arr[2]>0  )
        {
            rem1[i]= arr[i]%10000;
            rem2[i]= arr[i]%1000;
            rem3[i]= arr[i]%100;
            rem4[i]= arr[i]%10;
        }
        for(i=0;i<4;i++)
        {
            temp = 0;
            for(j=i+1;j<4;j++)
            {
                if(rem1[i]<rem1[j])
                {
                    temp = rem1[i];
                    rem1[i] = rem1[j];
                    rem1[j] = temp;
                }
            }
            for(j=i+1;j<4;j++)
            {
                if(rem2[i]>rem2[j])
                {
                    temp = rem2[i];
                    rem2[i] = rem2[j];
                    rem2[j] = temp;
                }
            }
            for(j=i+1;j<4;j++)
            {
                if(rem3[i]>rem3[j])
                {
                    temp = rem3[i];
                    rem3[i] = rem3[j];
                    rem3[j] = temp;
                }
            }for(j=i+1;j<4;j++)
            {
                if(rem4[i]<rem4[j])
                {
                    temp = rem4[i];
                    rem4[i] = rem4[j];
                    rem4[j] = temp;
                }
            }
        }
        System.out.println(rem1[0]+rem2[3]+rem3[0]+rem4[0]);

    }
}
