// import java.util.*;
// public class HashSet_eg {
//     public static void main(String[] args) {
//         Set<String> hs = new HashSet<>();
//         hs.add("Apple");
//         hs.add("Banana");
//         hs.add("Apple"); // Duplicate - won't be added
//         System.out.println(hs); // Output order is not guaranteed
//         System.out.println("Contains Banana? " + hs.contains("Banana")); // true
//     }
// }


// Operations
import java.util.*;

public class HashSet_eg {
    public static void main(String[] args) {
        Set<String> set1 = new HashSet<>(Arrays.asList("a", "b", "c"));
        Set<String> set2 = new HashSet<>(Arrays.asList("c", "d", "e"));
        
        System.out.println("Initial set1: " + set1);
        System.out.println("Initial set2: " + set2);
        
        set1.addAll(set2); // Union
        System.out.println("After addAll (union): " + set1);
        
        set1.retainAll(set2); // Intersection
        System.out.println("After retainAll (intersection): " + set1);
        
        set1.removeAll(set2); // Difference
        System.out.println("After removeAll (difference): " + set1);
        
        // Additional operations
        set1.add("x");
        System.out.println("After adding x: " + set1);
        System.out.println("Contains x: " + set1.contains("x")); // true
        System.out.println("Size: " + set1.size()); // 1
    }
}
