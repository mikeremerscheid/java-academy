package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class LinkedListCycleChecks {
    public static void basic_01() throws Exception { ListNode a=new ListNode(1);a.next=new ListNode(2);eq(false,LinkedListCycle.hasCycle(a)); }
    public static void basic_02() throws Exception { ListNode a=new ListNode(1),b=new ListNode(2);a.next=b;b.next=a;eq(true,LinkedListCycle.hasCycle(a)); }
    public static void edge_03() throws Exception { eq(false,LinkedListCycle.hasCycle(null)); }
    public static void edge_04() throws Exception { ListNode a=new ListNode(1);a.next=a;eq(true,LinkedListCycle.hasCycle(a)); }
    public static void main(String[] args) {
        run("basic_01", LinkedListCycleChecks::basic_01);
        run("basic_02", LinkedListCycleChecks::basic_02);
        run("edge_03", LinkedListCycleChecks::edge_03);
        run("edge_04", LinkedListCycleChecks::edge_04);
    }
}
