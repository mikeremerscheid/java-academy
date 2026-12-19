package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 38: WHY IS STRING IMMUTABLE?. See lessons/38.md. */
public class StringImmutability {
    public static String append(String original,String suffix){return original.concat(suffix);}
    public static String join(List<String> parts){StringBuilder b=new StringBuilder();for(String p:parts)b.append(p);return b.toString();}
}
