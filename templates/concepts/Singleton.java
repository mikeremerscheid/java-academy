package concepts;

import java.util.*;
import java.util.concurrent.*;

/**
 * # 40. THREAD-SAFE SINGLETON
 * 
 * Implement a Singleton (only one instance ever exists) that is thread-safe.
 * 
 * ## Contract
 * Private constructor; getInstance returns one instance, including concurrent callers.
 * 
 */
public class Singleton {
    private Singleton() {}

    public static Singleton getInstance() {
            throw new UnsupportedOperationException("TODO");
        }
}
