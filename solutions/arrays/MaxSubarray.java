package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 27: KADANE'S ALGORITHM (MAXIMUM SUBARRAY SUM). See lessons/27.md. */
public class MaxSubarray {
    public static int maxSubarraySum(int[] nums){if(nums.length==0)throw new IllegalArgumentException();int cur=nums[0],best=cur;for(int i=1;i<nums.length;i++){cur=Math.max(nums[i],cur+nums[i]);best=Math.max(best,cur);}return best;}
}
