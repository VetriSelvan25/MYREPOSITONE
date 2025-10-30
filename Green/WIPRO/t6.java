import java.util.*;
public class t6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char s = sc.next().charAt(0);
        char p = sc.next().charAt(0);
        System.out.println(s<p?s+","+p:p+","+s );
    }
}
