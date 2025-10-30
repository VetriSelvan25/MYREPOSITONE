class rect{
     int   l ;
      int  b;
      int Area =0;
    rect(){
        this(10,20);
        
    }
    rect(int x,int y){
         l = x;
        b=y;
      area();
    }
    void area(){
       Area = l*b;
        System.out.println(Area);
    }
    public static void main(String [] args){
        rect r= new rect();
}
}