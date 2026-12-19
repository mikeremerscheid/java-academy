package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class LRUCacheChecks {
    public static void basic_01() throws Exception { LRUCache c=new LRUCache(2);c.put(1,10);c.put(2,20);eq(10,c.get(1));c.put(3,30);eq(-1,c.get(2));eq(30,c.get(3)); }
    public static void basic_02() throws Exception { LRUCache c=new LRUCache(1);c.put(1,10);c.put(1,20);eq(20,c.get(1)); }
    public static void basic_03() throws Exception { LRUCache c=new LRUCache(2);c.put(1,10);c.put(2,20);c.put(1,11);c.put(3,30);eq(-1,c.get(2)); }
    public static void edge_04() throws Exception { LRUCache c=new LRUCache(0);c.put(1,1);eq(-1,c.get(1)); }
    public static void edge_05() throws Exception { raises(IllegalArgumentException.class,()->new LRUCache(-1)); }
    public static void main(String[] args) {
        run("basic_01", LRUCacheChecks::basic_01);
        run("basic_02", LRUCacheChecks::basic_02);
        run("basic_03", LRUCacheChecks::basic_03);
        run("edge_04", LRUCacheChecks::edge_04);
        run("edge_05", LRUCacheChecks::edge_05);
    }
}
