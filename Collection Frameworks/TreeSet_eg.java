// Natural Ordering
import java.util.*;
public class TreeSet_eg {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(20);
        numbers.add(25);
        System.out.println(numbers); // [5, 10, 20, 25]
        System.out.println("First: " + numbers.first()); // 5
        System.out.println("Last: " +numbers.last());    // 25
        System.out.println("SubSet: " + numbers.subSet(5, 20)); // [5, 10]
        System.out.println("HeadSet: "+numbers.headSet(20)); // [5, 10]
        System.out.println("TailSet: "+numbers.tailSet(10)); // [10, 20, 25]
    }
}

// Custom Order (Descending)
// import java.util.*;
// public class TreeSet_eg {
//     public static void main(String[] args) {
//         TreeSet<Integer> numbers = new TreeSet<>(Comparator.reverseOrder());
//         numbers.add(10);
//         numbers.add(5);
//         numbers.add(20);
//         numbers.add(25);
//         System.out.println(numbers); // [25, 20, 10, 5]
//         System.out.println("First: " + numbers.first()); // 25
//         System.out.println("Last: " +numbers.last());    // 5
//         System.out.println("SubSet: " + numbers.subSet(25, 10)); //  [25, 20]
//         System.out.println("HeadSet: "+numbers.headSet(20));      // [25]
//         System.out.println("TailSet: "+numbers.tailSet(20));    // [20, 10, 5]    
//     }
// }