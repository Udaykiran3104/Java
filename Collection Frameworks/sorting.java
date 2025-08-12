import java.util.*;
class Student implements Comparable<Student>{
              int id;
              String name;
              Student(int id,String name){
                            this.id = id;
                            this.name = name;
              }
              public int compareTo(Student other){
                            return Integer.compare(this.id, other.id);
              }
              public String toString() {
                            return id + " - " + name;
              }
}
public class sorting {
              public static void main(String[] args) {
                            ArrayList<Student> list  = new ArrayList<>();
                            list.add(new Student(3,"KIRAN"));
                            list.add(new Student(1,"UDAY"));
                            list.add(new Student(2,"UK"));
                            Collections.sort(list);
                            System.out.println(list);
              }           
}
