import java.util.*;
public class factzerocount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.close();
        int [][] arr = new int[n][m];
        int count = 0,temp=0;
        for (int i = 0; i <n;i++)
        {
            for (int j = 0; j <m;j++){
                arr[i][j]= sc.nextInt();
            }        }
        for (int i = 0; i<n;i++){
            temp=0;
            for (int j = m-1; j>0;j--){
                if (arr[i][j]>arr[i][j-1]){
                    temp = arr[i][j];
                    arr[i][j]= arr[i][j-1];
                    arr[i][j-1]=temp;
            }        }}
        for (int i = 0; i<n;i++)
            {int j=0;
                System.out.print(arr[i][j]+ " ");
            }    }}

