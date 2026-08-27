package day7;

public class Demo3 {
	 static void withdraw(int balance) {
	        if (balance == 0) {
	            System.out.println("Account Empty!");
	            return;
	        }

	        System.out.println("Withdraw: 2000");
	        balance = balance - 2000;
	        System.out.println("Balance: " + balance);

	        withdraw(balance);   // tail recursion
	    }
	    public static void main(String[] args) {
	        withdraw(10000);
	    }
}
