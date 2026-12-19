package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 17: SWAP TWO NUMBERS WITHOUT A TEMP VARIABLE. See lessons/17.md. */
public class SwapNumbers {
    public static int[] swap(int a,int b){a^=b;b^=a;a^=b;return new int[]{a,b};}
}
