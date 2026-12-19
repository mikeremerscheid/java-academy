package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 11: FIZZBUZZ. See lessons/11.md. */
public class FizzBuzz {
    public static void fizzBuzz(int n) { for(int i=1;i<=n;i++) System.out.println(i%15==0?"FizzBuzz":i%3==0?"Fizz":i%5==0?"Buzz":Integer.toString(i)); }
}
