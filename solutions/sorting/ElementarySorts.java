package sorting;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 29: BUBBLE, SELECTION AND INSERTION SORT. See lessons/29.md. */
public class ElementarySorts {
    // ---- Bubble sort ----
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            // After each pass the largest remaining value "bubbles" to the end,
            // so the inner loop can shrink by one each time.
            for (int i = 0; i < n - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;          // no swaps -> already sorted, stop
        }
    }

    // ---- Selection sort ----
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;                         // assume first is smallest
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) minIndex = j;
            }
            // Swap the minimum into position i.
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    // ---- Insertion sort ----
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];                         // element to insert
            int j = i - 1;

            // Shift larger elements one slot right to open a gap for key.
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;                         // drop key into the gap
        }
    }
}
