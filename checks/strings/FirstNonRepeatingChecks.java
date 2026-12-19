package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class FirstNonRepeatingChecks {
    public static void basic_01() throws Exception { eq('w',FirstNonRepeating.firstNonRepeating("swiss")); }
    public static void basic_02() throws Exception { eq('\0',FirstNonRepeating.firstNonRepeating("aabb")); }
    public static void basic_03() throws Exception { eq('b',FirstNonRepeating.firstNonRepeating("aabc")); }
    public static void edge_04() throws Exception { eq('\0',FirstNonRepeating.firstNonRepeating("")); }
    public static void edge_05() throws Exception { eq('你',FirstNonRepeating.firstNonRepeating("aa你")); }
    public static void main(String[] args) {
        run("basic_01", FirstNonRepeatingChecks::basic_01);
        run("basic_02", FirstNonRepeatingChecks::basic_02);
        run("basic_03", FirstNonRepeatingChecks::basic_03);
        run("edge_04", FirstNonRepeatingChecks::edge_04);
        run("edge_05", FirstNonRepeatingChecks::edge_05);
    }
}
