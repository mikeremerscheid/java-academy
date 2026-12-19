package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 24: MERGE TWO SORTED ARRAYS. See lessons/24.md. */
public class MergeSorted {
    public static int[] mergeSorted(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0;     // pointer into a
        int j = 0;     // pointer into b
        int k = 0;     // pointer into result

        // Compare fronts and take the smaller. "<=" keeps the merge stable.
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        // At most one of these loops runs: copy the leftovers.
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }
}
