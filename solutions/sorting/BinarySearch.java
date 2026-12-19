package sorting;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 28: BINARY SEARCH. See lessons/28.md. */
public class BinarySearch {
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {                     // <= so a 1-element range works
            int mid = low + (high - low) / 2;     // overflow-safe midpoint

            if (arr[mid] == target) {
                return mid;                       // found it
            } else if (arr[mid] < target) {
                low = mid + 1;                    // target is in the right half
            } else {
                high = mid - 1;                   // target is in the left half
            }
        }
        return -1;                                // range emptied, not present
    }
}
