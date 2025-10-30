import java.util.Scanner;
public class MissingData{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String s = sc.next();
String r = sc.next();
if (s.length() == r.length()){
System.out.println("NA");
} else {
int result = 0;
for (int i = 0; i < s.length(); i++) {
result ^= s.charAt(i);}
for (int i=0; i<r.length(); i++) {
result ^= r.charAt(i);}
System.out.println((char) result);}
sc.close();}}
