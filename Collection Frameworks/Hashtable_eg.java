
import java.util.*;

public class Hashtable_eg {
    public static void main(String[] args) {
        Hashtable<String, String> table = new Hashtable<>();

        // put()
        table.put("username", "admin");
        table.put("password", "admin123");

        // get()
        System.out.println("Username: " + table.get("username"));

        // containsKey, containsValue
        System.out.println("Contains key 'password'? " + table.containsKey("password"));
        System.out.println("Contains value 'admin123'? " + table.containsValue("admin123"));

        // remove()
        table.remove("password");

        // keySet, values, entrySet
        System.out.println("Keys: " + table.keySet());
        System.out.println("Values: " + table.values());

        for (Map.Entry<String, String> e : table.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        // size, isEmpty, clear
        System.out.println("Size: " + table.size());
        table.clear();
        System.out.println("Is empty? " + table.isEmpty());
    }
}
