package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 18: SUM OF DIGITS. See lessons/18.md. */
public class SumDigits {
    public static int sumOfDigits(int n){long x=Math.abs((long)n);int s=0;while(x>0){s+=(int)(x%10);x/=10;}return s;}
}
