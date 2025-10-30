 import java.util.Scanner;
public class GarmentsCompany {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int len = sc.nextInt();
int count=0;
int[] arr=new int[len];
for (int i = 0; i < len; i++){
arr[i]=sc.nextInt();}
for(int i=0;i<len;i++){
for(int j=2;j<=10;j++){
if(j*j==arr[i]){
count++;}}}
System.out.println(count);
}}