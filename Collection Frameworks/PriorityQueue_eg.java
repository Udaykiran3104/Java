import java.util.*;
public class PriorityQueue_eg {
              public static void main(String[] args) {
                            PriorityQueue<Integer> pq = new PriorityQueue<>();
                            pq.add(30);
                            pq.add(10);
                            pq.add(20);

                            System.out.println("Queue: " + pq); // Order not guaranteed in print
                            System.out.println("Head: " + pq.peek()); // 10

                            while (!pq.isEmpty()) {
                                          System.out.println("Polling: " + pq.poll());
                            }
                            
              }
}
