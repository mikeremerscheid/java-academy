package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 13: FACTORIAL. See lessons/13.md. */
public class Factorial {
    public static long factorial(int n){if(n<0||n>20)throw new IllegalArgumentException();long r=1;for(int i=2;i<=n;i++)r*=i;return r;}
    public static java.math.BigInteger factorialBig(int n){if(n<0)throw new IllegalArgumentException();java.math.BigInteger r=java.math.BigInteger.ONE;for(int i=2;i<=n;i++)r=r.multiply(java.math.BigInteger.valueOf(i));return r;}
}
