package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 33: IMPLEMENT A STACK USING AN ARRAY. See lessons/33.md. */
public class ArrayStack {
    private int[] data=new int[4]; private int size;
    public void push(int value){if(size==data.length)data=Arrays.copyOf(data,size*2);data[size++]=value;}
    public int pop(){if(isEmpty())throw new NoSuchElementException();return data[--size];}
    public int peek(){if(isEmpty())throw new NoSuchElementException();return data[size-1];}
    public boolean isEmpty(){return size==0;}
    public int size(){return size;}
}
