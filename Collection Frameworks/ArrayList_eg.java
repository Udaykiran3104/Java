// Integer Array List
import java.util.*;
public class ArrayList_eg{
              public static void main(String[] args) {
                            ArrayList<Integer> a = new ArrayList<>();
                            a.add(1);
                            System.out.println(a);
                            a.add(2);
                            System.out.println(a);
                            a.add(3);
                            System.out.println(a);
                            a.remove(2);
                            System.out.println(a);
                            System.out.println(a.size());
                            for(int i=0;i<a.size();i++){
                                          System.out.print(a.get(i)+" ");
                            }
                            System.out.println();
                            for(int x :a){
                                          System.out.println(x);
                            }
              }
}

// String ArrayList
// import java.util.ArrayList;
// public class ArrayList_eg {
//     public static void main(String[] args) {
//         ArrayList<String> fruits = new ArrayList<>();
//         fruits.add("Apple");
//         fruits.add("Banana");
//         fruits.add("Cherry");
//         fruits.add(1, "Orange"); // Insert at index 1
//         System.out.println(fruits); // [Apple, Orange, Banana, Cherry]
//         System.out.println(fruits.get(2)); // Banana
//     }
// }
