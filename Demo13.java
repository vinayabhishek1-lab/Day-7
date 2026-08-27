package day7;

public class Demo13 {
	 static void mergeSort(int[] a, int left, int right) {

	        if (left >= right) {
	            return;
	        }

	        int mid = (left + right) / 2;

	        mergeSort(a, left, mid);
	        mergeSort(a, mid + 1, right);

	        int[] temp = new int[right - left + 1];

	        int i = left;
	        int j = mid + 1;
	        int k = 0;

	        while (i <= mid && j <= right) {

	            if (a[i] < a[j]) {
	                temp[k++] = a[i++];
	            } else {
	                temp[k++] = a[j++];
	            }
	        }

	        while (i <= mid) {
	            temp[k++] = a[i++];
	        }

	        while (j <= right) {
	            temp[k++] = a[j++];
	        }

	        for (i = 0; i < temp.length; i++) {
	            a[left + i] = temp[i];
	        }
	    }

	    public static void main(String[] args) {

	        int[] numbers = {40, 10, 30, 50, 20, 60};

	        mergeSort(numbers, 0, numbers.length - 1);

	        for (int number : numbers) {
	            System.out.print(number + " ");
	        }
	    }
}
