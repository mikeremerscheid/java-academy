package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 42: SORT A LIST OF OBJECTS WITH COMPARATOR. See lessons/42.md. */
public class SortPeople {
    public static void sortPeople(List<Person> people){people.sort(Comparator.comparingInt(Person::age).thenComparing(Person::name));}
}
