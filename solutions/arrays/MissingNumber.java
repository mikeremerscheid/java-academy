package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 20: MISSING NUMBER IN 1..n. See lessons/20.md. */
public class MissingNumber {
    public static int findMissing(int[] arr,int n){long sum=(long)n*(n+1L)/2;for(int x:arr)sum-=x;return (int)sum;}
}
