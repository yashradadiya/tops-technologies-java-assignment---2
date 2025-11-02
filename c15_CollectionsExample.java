// CollectionsExample.java
import java.util.*;
public class CollectionsExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("a","b","a"));
        System.out.println("ArrayList: " + list);
        Set<String> s = new HashSet<>(list);
        System.out.println("HashSet (unique): " + s);
        Map<String,Integer> m = new HashMap<>(); m.put("one",1); m.put("two",2);
        System.out.println("HashMap: " + m);
    }
}
