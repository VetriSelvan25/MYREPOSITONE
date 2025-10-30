
import java.util.*;

public class if4 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        char s = sc.next().charAt(0);
        if((s>=65 && s<=90 ) || (s>=97&& s<=122)){
            System.out.println("Alphabets");
        } 
        else if(s>=48 && s<= 57){
            System.out.println("Digits");
        }
        else{
            System.out.println("Special Characters");
        }
    }
}
