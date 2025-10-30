public class inter {
   public static void main(String[] args) {
       Indianbank obj = new Indianbank("Vetri",116);
       obj.deposit2();
   } 
}
interface bank{
    void deposit();
    default void withdrawbank(){
        System.out.println("Bank Withdrawal");
    }
}
interface Statebank{
   void deposit1();
    default void withdrawst(){

        System.out.println("Statebank Withdrawal");
    }
}
class Indianbank implements bank,Statebank{
    int num;
    String name;
    Indianbank(String n,int m){
        num = m;
        name= n;
        System.out.println(num);
        System.out.println(name);
    }
    public void deposit2(){
        this.withdraw();
        bank.super.withdrawbank();//accessing inetrface from class ...so interface name must written before super
        Statebank.super.withdrawst();//accessing inetrface from class ...so interface name must written before super
        System.out.println("Indian bank");
    }
   public  void deposit (){
        System.out.println("Indian bank deposit");

    }
   public void deposit1(){
        System.out.println("Statebank bank deposit1");
    }
    public void withdraw(){
        System.out.println("Indian bank withdrawal");
    
}
}

