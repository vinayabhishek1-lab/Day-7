package day7;

public class binarysearchnames {
	 public static int binarysearch(String[] names, String target) {

	        int left = 0;
	        int right = names.length - 1;

	        while (left <= right) {

	            int mid = (left + right) / 2;

	            System.out.println("Checking: " + names[mid]);

	            if (names[mid].equals(target)) {
	                return mid;
	            } 
	            else if (target.compareTo(names[mid]) > 0) {
	                left = mid + 1;
	            } 
	            else {
	                right = mid - 1;
	            }
	        }

	        return -1;
	    }

	    public static void main(String[] args) {

	        String[] names = {"Amit", "Bharath", "Chetan", "akash", "Kiran", "Vinay", "Ravi"};
	        String target = "Vinay";

	        int result = binarysearch(names, target);

	        if (result != -1) {
	            System.out.println("Name found at index: " + result);
	        } 
	        else {
	            System.out.println("Name not found");
	        }
	    }
	}

