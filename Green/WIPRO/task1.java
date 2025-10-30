package WIPRO;

public class task1 {//class box
   int width,depth,height;
    task1(int w,int h,int d){
        width = w;
        height = h;
        depth = d;
    }
    int Vol(){
       int  volume = width *height *depth;
       return volume; 
    }
    public static void main(String[] args) {
        task1 obj = new task1(5,5,5);
       System.out.println( obj.Vol());
    }
}
