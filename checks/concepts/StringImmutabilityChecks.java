package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class StringImmutabilityChecks {
    public static void basic_01() throws Exception { String s="hello";eq("hello world",StringImmutability.append(s," world"));eq("hello",s); }
    public static void basic_02() throws Exception { eq("abc",StringImmutability.join(List.of("a","b","c"))); }
    public static void basic_03() throws Exception { eq("x",StringImmutability.append("x","")); }
    public static void edge_04() throws Exception { eq("",StringImmutability.join(List.of())); }
    public static void edge_05() throws Exception { eq("ab",StringImmutability.join(List.of("","a","","b"))); }
    public static void main(String[] args) {
        run("basic_01", StringImmutabilityChecks::basic_01);
        run("basic_02", StringImmutabilityChecks::basic_02);
        run("basic_03", StringImmutabilityChecks::basic_03);
        run("edge_04", StringImmutabilityChecks::edge_04);
        run("edge_05", StringImmutabilityChecks::edge_05);
    }
}
