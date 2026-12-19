package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 12: FIBONACCI. See lessons/12.md. */
public class Fibonacci {
    public static long fibIterative(int n) { if(n<0||n>92)throw new IllegalArgumentException(); if(n==0)return 0; long a=0,b=1; for(int i=1;i<n;i++){long t=a+b;a=b;b=t;}return b; }
    public static long fibMemo(int n) { if(n<0||n>92)throw new IllegalArgumentException();return memo(n,new long[n+1]); }
    private static long memo(int n,long[] m){if(n<2)return n;if(m[n]==0)m[n]=memo(n-1,m)+memo(n-2,m);return m[n];}
}
