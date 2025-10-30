import java.util.*;
class Rotate
{
      int index=0;
      int[] brr;
      int p=0;
    int[] rot(int [] a,int s,int m)
    {
        brr = new int[s];
       int r=m%s;
        for(int j = 0;j<s;j++)
        {
            index = (j+r)%s;
            brr[p++] = a[index];
         //   return brr;
           // System.out.print(a[index] +" ");
        }
        return brr;
    }
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        Rotate obj = new Rotate();
        int i=0,j=0;
        System.out.println("Enter the array size :");
        int n = sc.nextInt();
        System.out.println("Enter the elements :");
        int [] arr = new int[n];
        for(i = 0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("How many time to rotate:");
        int l = sc.nextInt();
     int  [] ans= obj.rot(arr,n,l);
     for(i=0;i<ans.length;i++){
          System.out.print(  ans[i]+" ");
    }
sc.close();}
}
