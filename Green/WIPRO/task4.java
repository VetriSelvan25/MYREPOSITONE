package WIPRO;
public class task4 {//class Animal
    public static void main(String [] args){
       Main t=new Main();
        bird b= new bird();
        t.eat();
        b.eat();
    }
}
class Main{
    void eat(){
        this.sleep();
        System.out.println("eat");
    
    }
    void  sleep(){
        System.out.println("Sleep");
    }
}
class bird extends Main{
    void eat(){
        this.sleep();
        System.out.println("bird eating");
    }
    void sleep(){
        this.fly();
        System.out.println("bird sleeping");
    }
    void fly(){
        System.out.println("bird flying");
    }
}