package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 21: FIND DUPLICATES. See lessons/21.md. */
public class FindDuplicates {
    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();   // keeps order, no repeats

        for (int num : arr) {
            if (!seen.add(num)) {         // add() == false -> already present
                duplicates.add(num);
            }
        }
        return duplicates;
    }
}
