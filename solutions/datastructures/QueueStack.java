package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 34: IMPLEMENT A STACK USING A QUEUE. See lessons/34.md. */
public class QueueStack {
    private final Queue<Integer> queue=new ArrayDeque<>();
    public void push(int value){queue.add(value);for(int i=1;i<queue.size();i++)queue.add(queue.remove());}
    public int pop(){return queue.remove();}
    public int peek(){return queue.element();}
    public boolean isEmpty(){return queue.isEmpty();}
}
