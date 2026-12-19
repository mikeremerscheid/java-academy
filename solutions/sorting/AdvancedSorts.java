package sorting;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 30: MERGE SORT AND QUICK SORT. See lessons/30.md. */
public class AdvancedSorts {
    // ---- Merge sort ----
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        int[] temp = new int[arr.length];  // allocate the buffer ONCE
        mergeSort(arr, temp, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) return;                     // 0 or 1 elements: sorted
        int mid = left + (right - left) / 2;

        mergeSort(arr, temp, left, mid);               // sort left half
        mergeSort(arr, temp, mid + 1, right);          // sort right half
        merge(arr, temp, left, mid, right);            // combine them
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        System.arraycopy(arr, left, temp, left, right - left + 1);  // snapshot

        int i = left;          // front of left half
        int j = mid + 1;       // front of right half
        int k = left;          // write position in arr

        while (i <= mid && j <= right) {
            // "<=" takes from the left on ties, keeping the sort stable.
            if (temp[i] <= temp[j]) arr[k++] = temp[i++];
            else                    arr[k++] = temp[j++];
        }
        // Copy any leftover left-half items. Leftover right-half items are
        // already in the correct place in arr, so no loop is needed for them.
        while (i <= mid) arr[k++] = temp[i++];
    }

    // ---- Quick sort (Lomuto partition, random pivot) ----
    private static final Random RNG = new Random();

    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) return;                       // base case
        int p = partition(arr, low, high);             // pivot lands at index p
        quickSort(arr, low, p - 1);                    // sort everything < pivot
        quickSort(arr, p + 1, high);                   // sort everything > pivot
    }

    private static int partition(int[] arr, int low, int high) {
        // Move a random element to the end to use as the pivot.
        swap(arr, low + RNG.nextInt(high - low + 1), high);
        int pivot = arr[high];

        int boundary = low;    // everything before this index is < pivot
        for (int i = low; i < high; i++) {
            if (arr[i] < pivot) {
                swap(arr, i, boundary++);              // grow the "small" zone
            }
        }
        swap(arr, boundary, high);                     // put pivot in its spot
        return boundary;
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
    }
}
