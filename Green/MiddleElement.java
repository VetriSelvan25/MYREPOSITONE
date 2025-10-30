import java.util.Scanner;
public class MiddleElement {
    int [] arr;
    int num;
    public void arrayinput( int num)
    {
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[num];
        for(int i =0;i<num;i++)
        {
            arr[i]= sc.nextInt();
    }
}
    public void  middle(){
         int n;
         
         n = (num/2)+1;
    System.out.println(arr[n]);
    }
    public static void main(String[] args) {
        MiddleElement obj = new MiddleElement();
        Scanner sc = new Scanner(System.in);
        obj.num = sc.nextInt();
        arrayinput(num);
       obj.middle();
       // System.out.println( obj.middle( ));
    }
}
