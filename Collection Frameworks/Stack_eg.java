import java.util.Stack;

public class Stack_eg {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        // push()
        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        System.out.println("Stack: " + stack); // [Java, Python, C++]

        // peek()
        System.out.println("Top Element: " + stack.peek()); // C++

        // pop()
        stack.pop();
        System.out.println("After Pop: " + stack); // [Java, Python]

        // search()
        System.out.println("Position of Java: " + stack.search("Java")); // 2

        // empty()
        System.out.println("Is stack empty? " + stack.empty()); // false
    }
}