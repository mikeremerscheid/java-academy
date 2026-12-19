package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 16: GCD AND LCM. See lessons/16.md. */
public class GcdLcm {
    public static long gcd(int a,int b){long x=Math.abs((long)a),y=Math.abs((long)b);while(y!=0){long t=x%y;x=y;y=t;}return x;}
    public static long lcm(int a,int b){if(a==0||b==0)return 0;return Math.abs((long)a/gcd(a,b)*b);}
}
