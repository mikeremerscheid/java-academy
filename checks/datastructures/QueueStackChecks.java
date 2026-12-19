package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class QueueStackChecks {
    public static void basic_01() throws Exception { QueueStack s=new QueueStack();s.push(1);s.push(2);eq(2,s.pop());eq(1,s.pop()); }
    public static void basic_02() throws Exception { QueueStack s=new QueueStack();s.push(7);eq(7,s.peek());eq(false,s.isEmpty()); }
    public static void basic_03() throws Exception { QueueStack s=new QueueStack();s.push(1);s.pop();s.push(3);eq(3,s.pop());eq(true,s.isEmpty()); }
    public static void edge_04() throws Exception { QueueStack s=new QueueStack();raises(NoSuchElementException.class,s::pop); }
    public static void edge_05() throws Exception { QueueStack s=new QueueStack();raises(NoSuchElementException.class,s::peek); }
    public static void main(String[] args) {
        run("basic_01", QueueStackChecks::basic_01);
        run("basic_02", QueueStackChecks::basic_02);
        run("basic_03", QueueStackChecks::basic_03);
        run("edge_04", QueueStackChecks::edge_04);
        run("edge_05", QueueStackChecks::edge_05);
    }
}
