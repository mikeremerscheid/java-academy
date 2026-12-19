package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 23: TWO SUM. See lessons/23.md. */
public class TwoSum {
    public static int[] twoSum(int[] nums,int target){Map<Long,Integer> seen=new HashMap<>();for(int i=0;i<nums.length;i++){long c=(long)target-nums[i];if(seen.containsKey(c))return new int[]{seen.get(c),i};seen.put((long)nums[i],i);}throw new IllegalArgumentException();}
}
