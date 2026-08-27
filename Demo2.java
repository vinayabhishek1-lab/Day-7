package day7;

public class Demo2 {
 static void count(int n) {
	 if(n==0) {
		 return;
	 }
	 System.out.println("calling count("+n+")");
	 count(n-1);
	 System.out.println("Return from count("+n+")");}
 public static void main(String[]args) {
	 count(5);
 }
}
