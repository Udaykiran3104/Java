import java.util.Vector;
public class Vector_eg{  
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>(3, 2);

        vector.add("Java");
        vector.add("Python");
        vector.add("C++");
        vector.add("JavaScript");

        System.out.println("Vector: " + vector); // [Java, Python, C++, JavaScript]

        System.out.println("Size: " + vector.size());
        System.out.println("Capacity: " + vector.capacity());

        vector.remove("C++");
        System.out.println("After removal: " + vector);

        System.out.println("Element at index 1: " + vector.get(1));

        vector.set(1, "Go");
        System.out.println("After set: " + vector);

        System.out.println("First element: " + vector.firstElement());
        System.out.println("Last element: " + vector.lastElement());
    }
}
