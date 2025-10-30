 import java.util.Scanner;
public class Mirror {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String w1 = sc.next();
String w2 = sc.next();
int result =0;
sc.close();
if (w1.length() != w2.length()) {
result=-1;}
if (w1.length() == 0) {
result=1;}
String doubledWord1 = w1 + w1;
if (doubledWord1.contains(w2)) {
result= 1;}
else {
result= -1;}
System.out.println(result);}}