package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 22: REVERSE AN ARRAY IN PLACE. See lessons/22.md. */
public class ReverseArray {
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
