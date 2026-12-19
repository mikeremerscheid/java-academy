package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class GcdLcmChecks {
    public static void basic_01() throws Exception { eq(6L,GcdLcm.gcd(12,18)); }
    public static void basic_02() throws Exception { eq(36L,GcdLcm.lcm(12,18)); }
    public static void basic_03() throws Exception { eq(1L,GcdLcm.gcd(7,11)); }
    public static void edge_04() throws Exception { eq(0L,GcdLcm.lcm(0,5)); }
    public static void edge_05() throws Exception { eq(2147483648L,GcdLcm.gcd(Integer.MIN_VALUE,0)); }
    public static void edge_06() throws Exception { eq(36L,GcdLcm.lcm(-12,18)); }
    public static void main(String[] args) {
        run("basic_01", GcdLcmChecks::basic_01);
        run("basic_02", GcdLcmChecks::basic_02);
        run("basic_03", GcdLcmChecks::basic_03);
        run("edge_04", GcdLcmChecks::edge_04);
        run("edge_05", GcdLcmChecks::edge_05);
        run("edge_06", GcdLcmChecks::edge_06);
    }
}
