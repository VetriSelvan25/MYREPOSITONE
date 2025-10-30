import java.util.*;
public class sumofmax {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int[] arr= new int[a];
    int i,j;
    int result=0;
    for(i=0;i<a;i++)
    {
        arr[i]= sc.nextInt();
    } 
    int temp=0;
   for(i=0;i<a;i++)
    { temp = 0;
        for(j=0;j<a;j++)
        {
            if(arr[i]<arr[j])
            {
                temp = arr[i];
                arr[i]= arr[j];
                arr[j]=temp;
            }
        }
    }
   
        result= arr[a-1]+arr[a-2];
    System.out.println(result);
}
}
