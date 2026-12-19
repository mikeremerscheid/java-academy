package arrays;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 26: ROTATE AN ARRAY. See lessons/26.md. */
public class RotateArray {
    public static void rotate(int[] nums,int k){int n=nums.length;if(n==0)return;k=Math.floorMod(k,n);rev(nums,0,n-1);rev(nums,0,k-1);rev(nums,k,n-1);}
    private static void rev(int[] a,int l,int r){while(l<r){int t=a[l];a[l++]=a[r];a[r--]=t;}}
}
