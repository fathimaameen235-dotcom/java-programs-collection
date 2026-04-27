package program;

import java.util.Arrays;

public class SortingArray {
    public static void main(String[] args) {
        int[] arr = {5,2,8,1};

        Arrays.sort(arr);

        for (int num : arr)
            System.out.print(num + " ");
    }
}