package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 41: PRODUCER-CONSUMER. See lessons/41.md. */
public class ProducerConsumer {
    public static List<Integer> transfer(int count,int capacity) throws InterruptedException {if(count<0||capacity<1)throw new IllegalArgumentException();BlockingQueue<Integer> q=new ArrayBlockingQueue<>(capacity);List<Integer> out=new ArrayList<>();Thread p=new Thread(()->{try{for(int i=1;i<=count;i++)q.put(i);q.put(-1);}catch(InterruptedException e){Thread.currentThread().interrupt();}});Thread c=new Thread(()->{try{int x;while((x=q.take())!=-1)out.add(x);}catch(InterruptedException e){Thread.currentThread().interrupt();}});p.setDaemon(true);c.setDaemon(true);p.start();c.start();try{p.join();c.join();}finally{p.interrupt();c.interrupt();}return out;}
}
