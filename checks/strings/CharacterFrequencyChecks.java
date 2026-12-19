package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class CharacterFrequencyChecks {
    public static void basic_01() throws Exception { eq(Map.of('b',1,'a',3,'n',2),CharacterFrequency.charFrequency("banana")); }
    public static void basic_02() throws Exception { eq(Map.of('x',3),CharacterFrequency.charFrequency("xxx")); }
    public static void basic_03() throws Exception { eq(Map.of(),CharacterFrequency.charFrequency("")); }
    public static void edge_04() throws Exception { eq(Map.of('A',1,'a',1),CharacterFrequency.charFrequency("Aa")); }
    public static void edge_05() throws Exception { eq(Map.of(' ',2),CharacterFrequency.charFrequency("  ")); }
    public static void main(String[] args) {
        run("basic_01", CharacterFrequencyChecks::basic_01);
        run("basic_02", CharacterFrequencyChecks::basic_02);
        run("basic_03", CharacterFrequencyChecks::basic_03);
        run("edge_04", CharacterFrequencyChecks::edge_04);
        run("edge_05", CharacterFrequencyChecks::edge_05);
    }
}
