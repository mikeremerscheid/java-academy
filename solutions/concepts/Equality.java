package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 37: DIFFERENCE BETWEEN == AND .equals(). See lessons/37.md. */
public class Equality {
    public static boolean sameReference(Object a,Object b){return a==b;}
    public static boolean sameValue(Object a,Object b){return Objects.equals(a,b);}
}
