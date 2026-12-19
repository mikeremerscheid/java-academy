package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ReverseLinkedListChecks {
    public static void basic_01() throws Exception { ListNode a=new ListNode(1);a.next=new ListNode(2);ListNode b=ReverseLinkedList.reverseList(a);eq(2,b.val);eq(true,b.next==a);eq(null,a.next); }
    public static void basic_02() throws Exception { ListNode a=new ListNode(9);eq(a,ReverseLinkedList.reverseList(a)); }
    public static void edge_03() throws Exception { eq(null,ReverseLinkedList.reverseList(null)); }
    public static void edge_04() throws Exception { ListNode a=new ListNode(1),b=new ListNode(2),c=new ListNode(3);a.next=b;b.next=c;eq(c,ReverseLinkedList.reverseList(a));eq(b,c.next);eq(a,b.next);eq(null,a.next); }
    public static void main(String[] args) {
        run("basic_01", ReverseLinkedListChecks::basic_01);
        run("basic_02", ReverseLinkedListChecks::basic_02);
        run("edge_03", ReverseLinkedListChecks::edge_03);
        run("edge_04", ReverseLinkedListChecks::edge_04);
    }
}
