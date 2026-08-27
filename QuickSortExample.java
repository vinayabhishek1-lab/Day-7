package day7;

public class QuickSortExample {
	static void quickSort(int[] numbers, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(numbers, low, high);

            quickSort(numbers, low, pivotIndex - 1);
            quickSort(numbers, pivotIndex + 1, high);
        }
    }

    static int partition(int[] numbers, int low, int high) {
        int pivot = numbers[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (numbers[j] < pivot) {
                i++;

                int temp = numbers[i];
                numbers[i] = numbers[j];
                numbers[j] = temp;
            }
        }

        int temp = numbers[i + 1];
        numbers[i + 1] = numbers[high];
        numbers[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] numbers = {40, 10, 30, 50, 20, 60};

        quickSort(numbers, 0, numbers.length - 1);

        System.out.println("Sorted array:");

        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}
