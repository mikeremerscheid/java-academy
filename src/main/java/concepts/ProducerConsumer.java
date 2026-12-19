package concepts;

import java.util.*;
import java.util.concurrent.*;

/**
 * # 41. PRODUCER-CONSUMER
 * 
 * Implement the producer-consumer pattern with threads: one thread produces
 *   items, another consumes them, sharing a bounded buffer.
 * 
 * ## Contract
 * Use two threads and bounded blocking queue; transfer 1..count in order. count >= 0 and capacity >= 1; otherwise reject.
 * 
 */
public class ProducerConsumer {
    public static List<Integer> transfer(int count,int capacity) throws InterruptedException {
            throw new UnsupportedOperationException("TODO");
        }
}
