package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class UniqueCharactersChecks {
    public static void basic_01() throws Exception { eq(true,UniqueCharacters.hasAllUniqueChars("abcdef")); }
    public static void basic_02() throws Exception { eq(false,UniqueCharacters.hasAllUniqueChars("hello")); }
    public static void basic_03() throws Exception { eq(true,UniqueCharacters.hasAllUniqueChars("Aa")); }
    public static void edge_04() throws Exception { eq(true,UniqueCharacters.hasAllUniqueChars("")); }
    public static void edge_05() throws Exception { eq(false,UniqueCharacters.hasAllUniqueChars("你你")); }
    public static void main(String[] args) {
        run("basic_01", UniqueCharactersChecks::basic_01);
        run("basic_02", UniqueCharactersChecks::basic_02);
        run("basic_03", UniqueCharactersChecks::basic_03);
        run("edge_04", UniqueCharactersChecks::edge_04);
        run("edge_05", UniqueCharactersChecks::edge_05);
    }
}
