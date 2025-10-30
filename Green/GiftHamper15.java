import java.util.Scanner;
public class GiftHamper15{
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int k=sc.nextInt();
int count=0;
int[] arr= new int[n];
for (int i = 0; i < n; i++) {
arr[i]=sc.nextInt();}
for(int a=0;a<n;a++){
for(int b=a+1;b<n;b++){
if(Math.abs(arr[a]-arr[b])==k){
count++;}
}
}
System.out.println(count);
}
}
