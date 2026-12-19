package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 25: MOVE ZEROS TO THE END. See lessons/25.md. */
public class MoveZeros {
    public static void moveZeros(int[] nums) {
        int write = 0;                    // next position for a non-zero

        // Pass 1: compact all non-zero values to the front, in order.
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                nums[write++] = nums[read];
            }
        }

        // Pass 2: everything from 'write' onward must be zero.
        while (write < nums.length) {
            nums[write++] = 0;
        }
    }
}
