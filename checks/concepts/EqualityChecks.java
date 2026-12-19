package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class EqualityChecks {
    public static void basic_01() throws Exception { eq(false,Equality.sameReference(new String("a"),new String("a"))); }
    public static void basic_02() throws Exception { eq(true,Equality.sameValue(new String("a"),new String("a"))); }
    public static void basic_03() throws Exception { Object a=new Object();eq(true,Equality.sameReference(a,a)); }
    public static void edge_04() throws Exception { eq(true,Equality.sameValue(null,null)); }
    public static void edge_05() throws Exception { eq(false,Equality.sameValue(null,"a")); }
    public static void main(String[] args) {
        run("basic_01", EqualityChecks::basic_01);
        run("basic_02", EqualityChecks::basic_02);
        run("basic_03", EqualityChecks::basic_03);
        run("edge_04", EqualityChecks::edge_04);
        run("edge_05", EqualityChecks::edge_05);
    }
}
