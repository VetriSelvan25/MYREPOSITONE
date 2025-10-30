import java.util.Scanner;

public class factorialzerocount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        int fact= 1,rem=0,count=0;
        for (int i = 1; i <=num; i++) {
            fact = fact * i;
            }
            while (fact!=0){
                rem = fact%10;
                if(rem==0){
                    count++;
                }
                fact = fact/10;
            }
            System.out.println(count);
    }
    
}
