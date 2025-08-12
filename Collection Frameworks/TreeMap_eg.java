import java.util.*;

public class TreeMap_eg {
    public static void main(String[] args) {
        TreeMap<String, Integer> tmap = new TreeMap<>();

        // put()
        tmap.put("Zebra", 500);
        tmap.put("Apple", 100);
        tmap.put("Mango", 300);

        // Natural sorting of keys
        System.out.println("TreeMap: " + tmap);

        // get, remove
        System.out.println("Get Mango: " + tmap.get("Mango"));
        tmap.remove("Zebra");

        // containsKey, containsValue
        System.out.println("Contains key 'Apple'? " + tmap.containsKey("Apple"));
        System.out.println("Contains value 100? " + tmap.containsValue(100));

        // SortedMap methods
        System.out.println("First key: " + tmap.firstKey());
        System.out.println("Last key: " + tmap.lastKey());
        System.out.println("HeadMap: " + tmap.headMap("Mango"));
        System.out.println("TailMap: " + tmap.tailMap("Apple"));
        System.out.println("SubMap: " + tmap.subMap("Apple", "Zebra"));

        // keySet, entrySet
        System.out.println("Keys: " + tmap.keySet());
        System.out.println("Values: "+tmap.values());
        System.out.println("Entries:");
        for (Map.Entry<String, Integer> e : tmap.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        // size, clear
        System.out.println("Size: " + tmap.size());
        tmap.clear();
        System.out.println("Is Empty: " + tmap.isEmpty());
    }
}
