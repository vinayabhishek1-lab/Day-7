package day7;

public class Demo4 {
    public static void main(String[] args) {
        int balance = 10000;

        while (balance > 0) {
            System.out.println("Withdraw: 2000");
            balance = balance - 2000;
            System.out.println("Balance: " + balance);
        }

        System.out.println("Withdrawal completed!");
    }
}