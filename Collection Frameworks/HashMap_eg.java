import java.util.*;

public class HashMap_eg {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // put()
        map.put("Apple", 100);
        map.put("Banana", 200);
        map.put("Mango", 150);

        // get()
        System.out.println("Value for Banana: " + map.get("Banana"));

        // containsKey(), containsValue()
        System.out.println("Contains key 'Apple'? " + map.containsKey("Apple"));
        System.out.println("Contains value 150? " + map.containsValue(150));

        // remove()
        map.remove("Banana");

        // keySet()
        System.out.println("Keys: " + map.keySet());

        // values()
        System.out.println("Values: " + map.values());

        // entrySet()
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        // size(), isEmpty()
        System.out.println("Size: " + map.size());
        System.out.println("Is empty? " + map.isEmpty());

        // clear()
        map.clear();
        System.out.println("After clear: " + map);
    }
}
