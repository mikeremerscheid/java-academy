package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class SimpleHashMapChecks {
    public static void basic_01() throws Exception { SimpleHashMap<String,Integer> m=new SimpleHashMap<>();m.put("a",1);eq(1,m.get("a")); }
    public static void basic_02() throws Exception { SimpleHashMap<String,Integer> m=new SimpleHashMap<>();m.put("Aa",1);m.put("BB",2);eq(1,m.get("Aa"));eq(2,m.get("BB")); }
    public static void basic_03() throws Exception { SimpleHashMap<String,Integer> m=new SimpleHashMap<>();m.put("a",1);m.put("a",2);eq(2,m.get("a")); }
    public static void edge_04() throws Exception { SimpleHashMap<String,Integer> m=new SimpleHashMap<>();m.put(null,3);eq(3,m.get(null)); }
    public static void edge_05() throws Exception { SimpleHashMap<String,Integer> m=new SimpleHashMap<>();eq(null,m.get("absent")); }
    public static void main(String[] args) {
        run("basic_01", SimpleHashMapChecks::basic_01);
        run("basic_02", SimpleHashMapChecks::basic_02);
        run("basic_03", SimpleHashMapChecks::basic_03);
        run("edge_04", SimpleHashMapChecks::edge_04);
        run("edge_05", SimpleHashMapChecks::edge_05);
    }
}
