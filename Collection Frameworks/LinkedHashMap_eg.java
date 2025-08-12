import java.util.*;

public class LinkedHashMap_eg {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lmap = new LinkedHashMap<>();

        // put()
        lmap.put(1, "Java");
        lmap.put(2, "Python");
        lmap.put(3, "C++");

        // get()
        System.out.println("Get 2: " + lmap.get(2));

        // containsKey, containsValue
        System.out.println("Contains key 1? " + lmap.containsKey(1));
        System.out.println("Contains value 'Python'? " + lmap.containsValue("Python"));

        // remove
        lmap.remove(3);

        // keySet, values
        System.out.println("Keys: " + lmap.keySet());
        System.out.println("Values: " + lmap.values());

        // entrySet
        for (Map.Entry<Integer, String> e : lmap.entrySet()) {
            System.out.println(e.getKey() + " => " + e.getValue());
        }

        // size, clear, isEmpty
        System.out.println("Size: " + lmap.size());
        lmap.clear();
        System.out.println("Is empty? " + lmap.isEmpty());
    }
}
