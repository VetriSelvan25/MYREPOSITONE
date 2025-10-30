import java.util.*;
public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        int i,j,even=0,odd=0,rem=0;
        int result = 0;
       // int[] arr = new int[10];
        //int[] brr = new int[10];
        while(num>0){
            rem=num%10;
            if(rem%2==0){
                even = even+rem;
            }
            else{
                odd = odd+rem;
            }
            num =num/10;
        }
        result= even *odd;
        System.out.println(result);
        }
    }

