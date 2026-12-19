package concepts;

import java.util.*;
import java.util.concurrent.*;

/**
 * # 38. WHY IS STRING IMMUTABLE?
 * 
 * Why is String immutable in Java, and what are the consequences?
 * 
 * ## Contract
 * Inputs non-null. Return concatenated text without changing originals; join in linear total character count.
 * 
 */
public class StringImmutability {
    public static String append(String original,String suffix) {
            throw new UnsupportedOperationException("TODO");
        }

    public static String join(List<String> parts) {
            throw new UnsupportedOperationException("TODO");
        }
}
