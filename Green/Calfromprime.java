import java.util.Scanner;
public class Calfromprime {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr= new int[n];
        int i ,j,sum=0,count =0,res=0;
        int p = 0;
        for( i = 0 ; i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
     //10   int res=0;
         res =arr[0]+arr[1];
        int choice =sc.nextInt();
        for(i= 2;i<n;i++)
        {
            count = 0;
            for(j=2;j<n;j++){
                if(i%j==0){
                    count++;
                  //  sum = sum + arr[i];
                }
            }
            if(count >1){
              //  arr[p++]= arr[i];
                res =res + arr[i]; 
                //sum = sum + arr[i];
            
            }
            else{
               // res =arr[0]+arr[1];
               // res =res + arr[i]; 
                  sum = sum + arr[i];
            }
        }
      //  System.out.println(sum);
//System.out.println(res);
if(choice ==1){
    System.out.println(sum);
}
else{
    System.out.println(res);
}
    }

}
