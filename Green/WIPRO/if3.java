import java.util.*;
public class if3 {
    

    public static void main(String [] args){
     Scanner sc = new Scanner(System.in);
   char s = sc.next().charAt(0);
        char p = sc.next().charAt(0);  
        if(s<p){
            System.out.println(s+","+p);
        }
        else{
             System.out.println(p+","+s);
        }
}
}
