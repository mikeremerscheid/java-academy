package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class SortPeopleChecks {
    public static void basic_01() throws Exception { List<Person> a=new ArrayList<>(List.of(new Person("Zoe",30),new Person("Adam",25),new Person("Bob",30)));SortPeople.sortPeople(a);eq(List.of(new Person("Adam",25),new Person("Bob",30),new Person("Zoe",30)),a); }
    public static void basic_02() throws Exception { List<Person> a=new ArrayList<>(List.of(new Person("B",1),new Person("A",1)));SortPeople.sortPeople(a);eq(List.of(new Person("A",1),new Person("B",1)),a); }
    public static void edge_03() throws Exception { List<Person> a=new ArrayList<>();SortPeople.sortPeople(a);eq(List.of(),a); }
    public static void edge_04() throws Exception { List<Person> a=new ArrayList<>(List.of(new Person("A",Integer.MAX_VALUE),new Person("B",Integer.MIN_VALUE)));SortPeople.sortPeople(a);eq(Integer.MIN_VALUE,a.get(0).age()); }
    public static void main(String[] args) {
        run("basic_01", SortPeopleChecks::basic_01);
        run("basic_02", SortPeopleChecks::basic_02);
        run("edge_03", SortPeopleChecks::edge_03);
        run("edge_04", SortPeopleChecks::edge_04);
    }
}
