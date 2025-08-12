// Collection frameworks
// The Java Collection Framework (JCF) is a unified architecture for storing, managing, and manipulating groups of objects (collections). It includes:
// Interfaces (like List, Set, Queue, Map)
// Classes (like ArrayList, HashSet, LinkedList, HashMap)
// Algorithms (like sorting and searching)

// Iterable Interface
// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.Iterator;
// public class Coll_frameworks{
//     public static void main(String[] args) {
//         // Create a Collection (ArrayList) and add elements
//         Collection<String> fruits = new ArrayList<>();
//         fruits.add("Apple");
//         fruits.add("Banana");
//         fruits.add("Orange");
//         fruits.add("Mango");
//         for (String fruit : fruits) {
//             System.out.println(fruit);  // The for-each loop internally calls iterator() to traverse the collection.
//         }
//         // Get an Iterator from the Collection using iterator()
//         Iterator<String> iterator = fruits.iterator();
//         // Iterate using hasNext() and next()
//         System.out.println("Fruits in the collection:");
//         while (iterator.hasNext()) {
//             String fruit = iterator.next();
//             System.out.println(fruit);
//         }
//         // Reset iterator (since iterator is exhausted after one pass)
//         iterator = fruits.iterator();
//         // Iterate and remove elements conditionally
//         System.out.println("\nRemoving fruits with length > 5:");
//         while (iterator.hasNext()) {
//             String fruit = iterator.next();
//             if (fruit.length() > 5) {
//                 iterator.remove(); // Safely remove the current element
//                 System.out.println("Removed: " + fruit);
//             }
//         }
//         // Display the updated collection
//         System.out.println("\nFruits after removal: " + fruits);
//     }
// }




// LinkedList
// import java.util.*;
// public class OOPJ{
//               public static void main(String[] args) {
//                             LinkedList<Integer> ll = new LinkedList<Integer>();
//                             for(int i =0 ;i<5;i++){
//                                           ll.add(i+1);
//                             }
//                             ll.add(9);
//                             ll.addFirst(1);
//                             ll.addLast(3);
//                             ll.add(1,4);
//                             ll.add(3,5);
//                             System.out.println("Linked list: "+ll);
//                             ll.remove(0);
//                             System.out.println(ll);
//                             System.out.println("Size of the linkedlist is :"+ll.size());
//                             for(int i = 0;i<ll.size();i++){
//                                           System.out.print(ll.get(i)+ "  ");
//                             }
//               }
// }

// Stack
// import java.util.*;
// public class OOPJ{
//               public static void main(String[] args) {
//                             Stack <Integer> s = new Stack<Integer>();
//                             for(int i =0;i<5;i++){
//                                           s.push(i+1);
//                             }
//                             System.out.println(s);
//                             s.pop();
//                             System.out.println(s);
//                             System.out.println(s.peek());
//                             System.out.println(s.capacity());
//                             s.push(5);
//                             System.out.println(s.capacity());
//                             for(int i = 0;i<5;i++){
//                                           s.push(i+6);
//                             }
//                             System.out.println(s);
//                             System.out.println(s.capacity());
//                             s.push(11);
//                             System.out.println(s.capacity());
//                             Iterator<Integer> itr = s.iterator();
//                             while (itr.hasNext()) {
//                                           System.out.print(itr.next() + " ");
//                             }
//                             s.pop();
//                             itr = s.iterator();
//                             // Iterator<Integer> ir = s.iterator();
//                             while(itr.hasNext()){
//                                           System.out.println(itr.next()+"  ");
//                             }
//               }
// }

// Stack implementation using araay concept
// public class Coll_frameworks {
//               private int maxSize;
//               private int top;
//               private int stackArray[];
//               public Coll_frameworks(int size) {
//                             maxSize = size;
//                             stackArray = new int[maxSize];
//                             top = -1;
//               }
//               public void push(int element) {
//                             if (top < maxSize - 1) {
//                                           stackArray[++top] = element;
//                             System.out.println("Pushed: " + element);
//                             } else {
//                                           System.out.println("Stack Overflow. Cannot push " + element);
//                             }
//               }
//               public void pop() {
//                             if (top >= 0) {
//                                           System.out.println("Popped: " + stackArray[top--]);
//                             } else {
//                                           System.out.println("Stack Underflow. Cannot pop from an empty stack.");
//                             }
//               }
//               public void display() {
//                             if (top >= 0) {
//                                           System.out.println("Stack elements:");
//                                           for (int i = 0; i <= top; i++) {
//                                                         System.out.println(stackArray[i]);
//                                           }
//                             } else {
//                                           System.out.println("Stack is empty.");
//                             }
//               }
//               public static void main(String[] args) {
//                             var stack = new Coll_frameworks(5);
//                             stack.push(1);
//                             stack.push(2);
//                             stack.push(3);
//                             stack.push(4);
//                             stack.push(5);
//                             stack.push(6);
//                             stack.display();
//                             stack.pop();
//                             stack.display();
//                             stack.pop();
//                             stack.pop();
//                             stack.display();
//               }
// }

// HashSet
// import java.util.*;
// public class Coll_frameworks {
//               public static void main(String[] args) {
//                             HashSet<String> hs = new HashSet<String>();
//                             hs.add("uday");
//                             hs.add("is");
//                             hs.add("good");
//                             hs.add("boy");
//                             hs.add("boy");
//                             Iterator <String> itr = hs.iterator();
//                             while(itr.hasNext()){
//                                           System.out.println(itr.next()+" ");
//                             }
//                             hs.add("uday");
//                             System.out.println(hs);
//               }
// }

