package WIPRO;

public class task3 {//classs Patient 
    String name;
    double height,weight;
    double result;
    task3(String n,double h,double w){
        name= n;
        height=h;
        weight= w;
    }
double computeBmi(){
    result = weight/(height * height) ;
    return result;
}
public static void main (String [] args){
    task3 o = new task3("asdf",1.2,75);
    o.computeBmi();
    System.out.println( o.computeBmi());
}
}
