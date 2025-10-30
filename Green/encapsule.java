import java.util.Scanner;
class Bank{
    private  long Accnum;
    private String Acchold;
    private double Balance;
   /* Bank(long n,String h,double b)
    {
        Accnum = n;
        Acchold = h;
        Balance =b;
    }*/
    void getinputs(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Account num : ");
         Accnum =sc.nextInt();
          System.out.println("Enter the Balance amount : ");
        Balance =sc.nextDouble();
        sc.nextLine();
         System.out.println("Enter the Account holder name : ");
         Acchold =sc.next();
    }
    void showWithdrawal(int w){
        if(Balance<w){
            System.out.println("You can't Withdraw");
        }
        else{
            Balance -=w;
            System.out.println("Withdrawal amount :" + w);
        }
    }
    void showDeposit(int d){
       Balance = Balance+d;
         System.out.println("Deposit : "+ d);
            }
    void Display(){
        System.out.println("Final Balance : "+Balance);
    }
}
class Main{
    public static void main(String [] args){
  
    // Bank B= new Bank(123456,"asdfgh",10000);
    Bank B = new Bank();
    B.getinputs();
        B.showWithdrawal(500);
        B.showDeposit(5000);
        B.Display();
    }

}