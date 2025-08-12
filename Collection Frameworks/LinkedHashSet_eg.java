import java.util.*;
public class LinkedHashSet_eg {
    public static void main(String[] args) {
        Set<String> lhs = new LinkedHashSet<>();
        lhs.add("Red");
        lhs.add("Blue");
        lhs.add("Green");

        System.out.println(lhs); // [Red, Blue, Green] – maintains insertion order
    }
}