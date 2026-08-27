package day7;

public class Demo10 {
    public static void main(String[] args) {

        String[] names = {
            "akash", "anand", "jack", "karthik",
            "oggy", "rakshitha", "suhas", "vinay"
        };

        String target = "jaya";

        int start = 0;
        int end = names.length - 1;

        String floor = null;
        String ceil = null;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (names[mid].equals(target)) {
                floor = names[mid];
                ceil = names[mid];
                break;
            } else if (names[mid].compareTo(target) < 0) {
                floor = names[mid];
                start = mid + 1;
            } else {
                ceil = names[mid];
                end = mid - 1;
            }
        }

        System.out.println("Floor = " + floor);
        System.out.println("Ceil = " + ceil);
    }
}