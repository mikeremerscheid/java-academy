package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ArrayStackChecks {
    public static void basic_01() throws Exception { ArrayStack s=new ArrayStack();s.push(1);s.push(2);eq(2,s.pop());eq(1,s.pop()); }
    public static void basic_02() throws Exception { ArrayStack s=new ArrayStack();s.push(7);eq(7,s.peek());eq(1,s.size()); }
    public static void basic_03() throws Exception { ArrayStack s=new ArrayStack();for(int i=0;i<20;i++)s.push(i);for(int i=19;i>=0;i--)eq(i,s.pop()); }
    public static void edge_04() throws Exception { ArrayStack s=new ArrayStack();eq(true,s.isEmpty());raises(NoSuchElementException.class,s::pop); }
    public static void edge_05() throws Exception { ArrayStack s=new ArrayStack();raises(NoSuchElementException.class,s::peek); }
    public static void main(String[] args) {
        run("basic_01", ArrayStackChecks::basic_01);
        run("basic_02", ArrayStackChecks::basic_02);
        run("basic_03", ArrayStackChecks::basic_03);
        run("edge_04", ArrayStackChecks::edge_04);
        run("edge_05", ArrayStackChecks::edge_05);
    }
}
