import java.util.*;
public class Odddiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        sc.close();
        int odd=0,rem=0;
       
        while(num>0){
            rem=num%10;
            if(rem%2!=0){
                odd = odd+rem;
            }
            num =num/10;
        }
         System.out.println(odd);
        }
    }


