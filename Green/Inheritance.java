public class Inheritance{
    public static void main(String[] args){
Child obj = new Child("Vetri",22,"SVVK");
obj.show();
    }
}
class Grandpa {
    String name;
    Grandpa(String name){
        this.name = name;
    }
    void show(){
        System.out.println(name);
    }
}
class Parent extends Grandpa{
      int age;
    Parent(String name,int age){
        super(name);
        this.age=age;
    }
     void show(){
        super.show();
        System.out.println(age);
    }
}
class Child extends Parent{
    String School;
    Child(String name,int age,String School){
        super(name,age);
        this.School = School;
    }
    void show(){
        super.show();
        System.out.println(School);
    }
}
