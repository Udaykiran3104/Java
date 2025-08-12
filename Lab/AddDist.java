package Lab;

import java.util.Scanner;
// Java is a high-level, object-oriented programming language known for its portability, platform independence through the Java Virtual Machine (JVM), and extensive standard libraries.
// Object-oriented programming (OOP) is a programming paradigm that organizes code into objects, which are instances of classes, and emphasizes concepts such as encapsulation, inheritance, and polymorphism to structure and design code.

// Polymorphism enables objects of different classes to be treated as objects of a common superclass.
// Encapsulation: Bundling data and methods that operate on that data within a single unit (class).
// Inheritance: A mechanism that allows a class to inherit properties and behaviors from another class.
// Abstraction: Hiding the implementation details and exposing only what is necessary.

// A class in Java is a blueprint for creating objects, encapsulating data, and defining methods.
// Objects in Java are instances of classes, representing real-world entities, and encapsulate data and behavior.

// A constructor in Java is a special method within a class that is automatically called when an object is instantiated, used to initialize the object's state.
// A method in Java is a block of code within a class that performs a specific task, and it can be called to execute that task.


public class AddDist {
              int feet;
              int inches;

              public void Read() {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the number of Feet:");
                            feet = sc.nextInt();
                            System.out.println("Enter the Number of Inches:");
                            inches = sc.nextInt();
              }

              public void Display() {
                            System.out.print("The Distance is " + feet + " Feet and " + inches + " Inches.\n");
              }

              public void Add(AddDist D1, AddDist D2) {
                            inches = D1.inches + D2.inches;
                            feet = D1.feet + D2.feet + (inches / 12);
                            inches = inches % 12;
              }

              public static void main(String[] args) {
                            int ch;
                            Scanner sc = new Scanner(System.in);
                            while (true) {
                                          System.out.print("Enter the option : 0 for continue and 1 for exit");
                                          ch = sc.nextInt();
                                          switch (ch) {
                                                        case 0:
                                                                      AddDist d1 = new AddDist();
                                                                      AddDist d2 = new AddDist();
                                                                      AddDist d3 = new AddDist();
                                                                      System.out.println("Enter the first distance:");
                                                                      d1.Read();
                                                                      System.out.println("\nEnter the second distance:");
                                                                      d2.Read();
                                                                      d3.Add(d1, d2);
                                                                      System.out.println("Sum:");
                                                                      d3.Display();
                                                                      break;
                                                        case 1:
                                                                      System.exit(0);
                                          }

                            }

              }
}
