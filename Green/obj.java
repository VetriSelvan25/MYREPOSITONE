public class obj {
    class A{
	String empn;
    int empid;
    String dept;
    static String com;
    A(String e,int id,String d,String c){
    	empn=e;
    	empid=id;
    	dept=d;
    	com=c;
    }
    void display() {
    	System.out.println(empn,empid,dept,com);
    }
}
public class OOP {
	public static void main(String[] args) {
		A a=new A("kvya",56,"SE","zoho");
		a.display();
		
		
	}
	

}
