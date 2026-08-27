package day7;

public class Demo7 {
	 static String correctPassword = "231";

	    public static void main(String[] args) {

	        String[] passwords = {"123", "456", "789", "231"};

	        for (int i = 0; i < passwords.length; i++) {

	            System.out.println("Trying: " + passwords[i]);

	            if (passwords[i].equals(correctPassword)) {
	                System.out.println("Password found: " + passwords[i]);
	                break;
	            }

	            System.out.println("Wrong password. Try another.");
	        }
}
}
