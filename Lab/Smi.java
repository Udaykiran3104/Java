package Lab;
// Serialization is the process of converting an object's state (its data) into a byte stream, 

// and deserialization is the process of reconstructing the object from that byte stream.

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.util.Scanner;
import java.io.Serializable;

class Person implements Serializable {
              String name;
              int id;

              public Person(int id, String name) {
                            this.id = id;
                            this.name = name;
              }
}

class Student extends Person {
              String branch;
              int fee;

              public Student(int id, String name, String branch, int fee) {
                            super(id, name);
                            this.branch = branch;
                            this.fee = fee;
              }
}

public class Smi {
              public static void main(String[] args) {
                            try {
                                          Scanner sc = new Scanner(System.in);
                                          System.out.println("Enter the Student ID:");
                                          int id = sc.nextInt();
                                          System.out.println("Enter the Student Name :");
                                          String name = sc.next();
                                          System.out.println("Enter the branch :");
                                          String branch = sc.next();
                                          System.out.println("Enter the Fee :");
                                          int fee = sc.nextInt();
                                          Student s1 = new Student(id, name, branch, fee);
                                          FileOutputStream fout = new FileOutputStream("f.txt");
                                          ObjectOutputStream out = new ObjectOutputStream(fout);
                                          out.writeObject(s1);
                                          out.flush();
                                          out.close();
                                          System.out.println("Serialization process success");
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
                            try {
                                          ObjectInputStream in = new ObjectInputStream(new FileInputStream("f.txt"));
                                          Student s = (Student) in.readObject();
                                          System.out.println("After deserializing the object...");
                                          System.out.println(s.id + "  " + s.name + "  " + s.branch + "  " + s.fee);
                                          in.close();
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }
}
