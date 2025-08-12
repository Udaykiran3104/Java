
import java.util.*;

public class LinkedList_eg {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("Java");
        list.addFirst("C++");
        list.addLast("Python");

        System.out.println("List: " + list); // [C++, Java, Python]

        // Access elements
        System.out.println("First: " + list.getFirst()); // C++
        System.out.println("Last: " + list.getLast());   // Python

        // Remove elements
        list.removeFirst(); // C++ removed
        list.remove("Python");

        System.out.println("After removal: " + list); // [Java]

        // Replace element
        list.set(0, "JavaScript");
        System.out.println("After set: " + list); // [JavaScript]

        // Stack operations
        list.push("C");
        System.out.println("After push: " + list); // [C, JavaScript]

        list.pop();
        System.out.println("After pop: " + list); // [JavaScript]
    }
}