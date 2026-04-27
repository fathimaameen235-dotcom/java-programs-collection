package program;

public class SmallestElement {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8};
        int min = arr[0];

        for (int num : arr)
            if (num < min) min = num;

        System.out.println("Smallest: " + min);
    }
}