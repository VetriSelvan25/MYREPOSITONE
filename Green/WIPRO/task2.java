package WIPRO;

public class task2 {//class calculator
  static  int Intresult=0;
     double result =0;
    static int powerInt(int n,int m){
        int Intresult = (int)Math.pow(n,m);
       return Intresult;
    }
    static double powerDouble(double n,double m){
        double result = Math.pow(n,m);
        return result;
    }
    public static void main(String [] args){
          System.out.println( powerInt(5,5));
         System.out.println(powerDouble(5,5));
    }
}
