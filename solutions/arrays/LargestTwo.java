package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 19: LARGEST AND SECOND LARGEST ELEMENT. See lessons/19.md. */
public class LargestTwo {
    public static int[] largestTwo(int[] arr){long a=Long.MIN_VALUE,b=Long.MIN_VALUE;for(int x:arr){if(x>a){b=a;a=x;}else if(x<a&&x>b)b=x;}if(b==Long.MIN_VALUE)throw new IllegalArgumentException();return new int[]{(int)a,(int)b};}
}
