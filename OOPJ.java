// Classes and objects are the two main aspects of object-oriented programming.
// Everything in Java is associated with classes and objects, along with its attributes and methods. 
// For example: in real life, a car is an object. The car has attributes, such as weight and color, and methods, such as drive and brake.
// A Class is like an object constructor, or a "blueprint" for creating objects.

// Objects & Classes
// // Access Members of a Class
// public class OOPJ{
//               int a = 5;
// public static void main(String[] args){
//               OOPJ object = new OOPJ();
//               System.out.println("a = "+object.a);
// }
// }
// public class OOPJ{
//               int num = 4;
//               void a(){
//                             System.out.println("UDAY");
//               }
//               void b(){
//                             System.out.println("KIRAN");
//               }
//               public static void main(String[] args){
//                             OOPJ check = new OOPJ();
//                             System.out.println(check.num);
//                             check.a();
//                             check.b();
//               }
// }

// class Student{
//               String name;
//               int age ;
//               public void Studentinfo(){
//                             System.out.println("Name : "+name+"  Age : "+ age);
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             Student s1 = new Student();
//                             s1.name = "uday";
//                             s1.age = 19;
//                             s1.Studentinfo();
//               }
// }

// Static vs. Public
// Static methods can be called without creating objects
// Public methods must be called by creating objects
// public class OOPJ {
//   // Static method
//   static void myStaticMethod() {
//     System.out.println("Static methods can be called without creating objects");
//   }
//   // Public method
//   public void myPublicMethod() {
//     System.out.println("Public methods must be called by creating objects");
//   }
//   // Main method
//   public static void main(String[] args) {
//     myStaticMethod(); // Call the static method
//     // myPublicMethod(); This would compile an error
//     OOPJ myObj = new OOPJ(); // Create an object of Main
//     myObj.myPublicMethod(); // Call the public method on the object
//   }
// }

// Creation of Immutable class
// An immutable class is a class whose instances cannot be modified after creation. To create an immutable class, follow these principles:
// Declare the class as final to prevent it from being extended.
// Declare all fields as private and final to ensure they cannot be modified once initialized.
// Provide a constructor to initialize the object.
// Avoid providing methods that can modify the internal state.
// Make class as final
// Make variables as private and final
// No setter method
// final class A{
//               private final String name;
//               private final int age;
//               public A(String s ,int a){
//                             this.name = s;
//                             this.age = a;
//               }
//               public String getName() {
//                             return name;
//               }
//               public int getAge() {
//                             return age;
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//               A obj = new A("uday", 19) ;
//               System.out.println(obj.getName());
//               System.out.println(obj.getAge());
//               // obj.age = 20;
//               // System.out.println(obj.age); // It gives Compile time Error
// }
// }

// A constructor in Java is a special method that is used to initialize objects.
// The constructor is called when an object of a class is created.
// It can be used to set initial values for object attributes:

// Parameter constructor
// class Student{
//               String name;
//               int age ;
//               protected void Studentinfo(){
//                             System.out.println("Name : "+name+"  Age : "+ age);
//               }
//               Student(String name ,int age){   // parameter constructor
//                             this.name = name;
//                             this.age = age;
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             var s1 = new Student("uday",19);
//                             s1.Studentinfo();
//               }
// }

// Non Parameter constructor
// class Student{
//               String name;
//               int age ;
//               public void Studentinfo(){
//                             System.out.println("Name : "+name+"  Age : "+ age);
//               }
//               Student(){
//                             System.out.println("Student details");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             Student s1 = new Student();
//                             s1.name = "uday";
//                             s1.age = 19;
//                             s1.Studentinfo();
//               }
// }

// Calling a Constructor from Another Constructor
// class A{
//           String name;
//           int age;
//           public A(String name){
//               this(name,20);
//           }
//           public A(String name,int age){
//               this.name = name;
//               this.age = age;
//           }
//           public void info(){
//               System.out.println("Name : "+name+" ; Age : "+age);
//           }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                            var ob = new A("UDAY");
//                            ob.info();
//                            var ob1 = new A("kiran",19);
//                            ob1.info();
//               }
// }

//  Copy constructor
//  class Student{
//               String name;
//               int age ;
//               public void Studentinfo(){
//                             System.out.println("Name : "+name+"  Age : "+ age);
//               }
//               Student(Student a){
//                             this.name = a.name;
//                             this.age = a.age;
//               }
//               Student(){
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             Student s1 = new Student();
//                             s1.name = "uday";
//                             s1.age = 19;
//                             Student s2 = new Student(s1);
//                             s2.Studentinfo();
//                             Student s3 = new Student(s2);
//                             s3.Studentinfo();
//               }
// }





// Inheritence
// In Java, it is possible to inherit attributes and methods from one class to another.
// To inherit from a class, use the extends keyword.
//
// subclass (child) - the class that inherits from another class
// superclass (parent) - the class being inherited from
// 
// class Student{
//               String name;
//               int age;
//               void info(){
//                             System.out.println("Name :"+name+"  Age:"+age);
//               }      
// }
// class School extends Student{
//               String sname;
//               void info(){
//                             System.out.println("Name :"+name+"  Age:"+age+"  SCHOOL: "+sname);
//               }
// }
// class College extends Student{
//               String cname;
//               void info(){
//                             System.out.println("Name :"+name+"  Age:"+age+"  COLLEGE :"+cname);
//               }
// }
// public class OOPJ{
//               public static void main(String[] args){
//                             Student s1 = new Student();
//                             s1.name = "uday";
//                             s1.age = 19;
//                             School s2 = new School();
//                             s2.name = "kiran";
//                             s2.age = 15;
//                             s2.sname = "Narayana";
//                             College s3 = new College();
//                             s3.name = "RAJU";
//                             s3.age = 21;
//                             s3.cname = "REVA";
//                             s1.info();
//                             s2.info();
//                             s3.info();
//               }
// }



// Polymorphism
// Polymorphism enables objects of different classes to be treated as objects of a common superclass.
// Polymorphism means "many forms", and it occurs when we have many classes that are related to each other by inheritance.
// class Animal {
//     void sound() {
//         System.out.println("Animal makes a sound");
//     }
// }
// class Dog extends Animal {
//     void sound() {
//         System.out.println("Dog barks");
//     }
// }
// class Cat extends Animal {
//     void sound() {
//         System.out.println("Cat meows");
//     }
// }
// public class OOPJ {
//     public static void main(String[] args) {
//         Animal a = new Animal();
//         a.sound(); 
//         a = new Dog();
//         a.sound(); 
//         a = new Cat();
//         a.sound();
//     }
// }

// Method Overloading
//  Method Overloading allows a class to have multiple methods with the same name but different parameter lists.
// class Student{
//               String name;
//               int age;
//               public void printinfo(String name){
//                             System.out.println("Name :"+name);
//               }
//               public void printinfo(int age){
//                             System.out.println("Age :"+age);
//               }
//               public void printinfo(String name,int age){
//                             System.out.println("Name :"+name+"  Age :"+age);
//               }
//               public void printinfo(){
//                             System.out.println("Name :"+name+"  Age :"+age);
//               }
//               public void printinfo(int age,String name){
//                             System.out.println("Name :"+name+"  Age :"+age);
//               }
//               // public int printinfo(int age,String name){
//               //               return age;  // invalid
//               // }
// }
// public class OOPJ{
//               public static void main(String[] args){
//                             Student s1 = new Student();
//                             s1.name = "uday";
//                             s1.age = 19;
//                             s1.printinfo(s1.name);
//                             s1.printinfo(s1.age);
//                             s1.printinfo(s1.name,s1.age);
//                             s1.printinfo();
//                             s1.printinfo(s1.age,s1.name);
//               }
// }

// Method Overriding
// Overriding occurs when a subclass (child class) has the same method as the parent class
// class Animal{
//               void info(){
//                             System.out.println("It is a Animal");
//               }
// }
// class dog extends Animal{
//               void info(){
//                             System.out.println("It is a Dog");
//               }
// }
// public class OOPJ{
//               public static void main(String[] args){
//                             Animal a = new Animal();
//                             a.info();
//                             a = new dog(); // or Animal d = new dog;
//                             a.info();
//               }
// }



// final keyword
// when we use the final keyword before the class ,it means we can not inherit the class.
// If you make your method final,then no one can override it.
// final class A{
//               String name = "uday";
//               final public void info(){
//                             System.out.println("My name is "+name);
//               }
// }
// class B extends A{  // It is giving error
//               int age =19;
//               public void info(){
//                             System.out.println("Name :"+name+"Age:"+age);
//               }
// }
// public class OOPJ{
//               public static void main(String []args){
//                             final int a = 5;
//                             // a = 10 It gives error
//                             System.out.println(a);
//                             A ob = new A();
//                             ob.info();
//               }
// }

// Object Class equals toString hashcode in Java
// class Mobile{
//               String Company = "OPPO";
//               int price = 10000;
//               // If i create a method toString,it will exeute this method.
//               public String toString(){
//                             return Company +" "+ price;
//               }
// }
// public class OOPJ{
//               public static void main(String []args){
//                             Mobile obj = new Mobile();
//                             System.out.println(obj);                // It prints Mobile@4617c264 before we create a method toString in the Mobile class
//                             System.out.println(obj.toString());      // It prints Mobile@4617c264 before we create a method toString in the Mobile class
//               }
// }

// Upcasting and Downcasting in Java
// Upcasting -->  Converting a subclass type to a superclass type.
// Downcasting --> Converting a superclass type back to a subclass type.
// class A{
//               public void info1(){
//                             System.out.println("Uday");
//               }
// }
// class B extends A{
//               public void info2(){
//                             System.out.println("kiran");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             A obj = (A) new B();          // Object is B,but it refers to A ,it means upcasting
//                             obj.info1();
//                             // obj.info2();   // it gives error even the object is B ,but it refers to A
//                             B obj1 = (B) obj;
//                             obj1.info2();    // Down casting
//               }
// }

// Abstract Keyword in Java
// abstract keyword can be used with classes or methods only, not variables.
// It means that we cannot create an instance of this class using 'new' operator.
// We have to use inheritance for creating instances of such classes.
// The purpose of making a class abstract is to provide a blueprint for other classes.
// if you have abstract method in a class,then we have to make the classs as abstract class.
// abstract class Car{
//               public abstract void run();
//               public void playmusic(){
//                             System.out.println("Music playing");
//               }
// }
// class BMW extends Car{
//               // It is necessary to define the all abstact methods that was declared in the above abstract class
//               public void run() {
//                             System.out.println("BMW is Running..");
//               }
// }
// class Tata extends Car{
//               public void run() {
//                             System.out.println("Tata is Running..");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Car obj = new Tata();
//                             obj.playmusic();
//                             obj.run();  
//                             obj = new BMW();
//                             obj.playmusic();
//                             obj.run();
//               }
// }

// Super keyword
// The super keyword in Java is used to refer to the immediate parent class of a subclass. 
// It serves multiple purposes, allowing a subclass to access or invoke members (fields, methods, or constructors) of its parent class.
// class Parent {
//     int x = 10;
// }
// class Child extends Parent {
//     int x = 20;
//     void display() {
//         System.out.println("Child x: " + x);          // Accesses Child's x
//         System.out.println("Parent x: " + super.x);    // Accesses Parent's x
//     }
// }
// public class OOPJ{
//     public static void main(String[] args) {
//         Child child = new Child();
//         child.display();
//     }
// }

// Class.forName() in Java
// Class.forName() is a static method of the Class class in Java, used to dynamically load a class at runtime.
// class Example {
//     static {
//         System.out.println("Class Loaded!");
//     }
// }
// public class OOPJ{
//     public static void main(String[] args) {
//         try {
//             Class.forName("Example");  // Dynamically loads the class
//         } catch (ClassNotFoundException e) {
//             System.out.println("Class not found!");
//         }
//     }
// }





// Nested Classes

// Static Nested Classes
// Declared inside another class with the static keyword
// You do not need an instance of Outer to create a Nested object
// Unlike non-static (inner) classes, it does not hold a hidden reference to an Outer instance
// public class OOPJ{
//               static class A{
//                             public void show(){
//                                           System.out.println("hello");
//                             }
//               }
//               public static void main(String[] args) {
//                             A obj = new A();
//                             obj.show();
//                             OOPJ.A ob = new OOPJ.A();
//                             ob.show();
//                             var a = new A();
//                             a.show();
//               }
//               // Since class A is a static nested class, not a regular inner class, Therefore, the outer class object is not required. 
//               // You can directly create an object of static nested class like this.
// }

// Non-Static Nested Classes (Inner Classes) -  Member Inner Class
// it can access all the members (data members and methods) of outer class including private.
// class A{
//               private int a = 10;
//               class B{
//                             public void show(){
//                                           System.out.println("hello "+a);
//                             }
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             A ob = new A();
//                             A.B ob1 = ob.new B();
//                             // A.B ob1 = new A.B();  When if we make the inner class as static 
//                             ob1.show();                        
//               }
// }

// Non-Static Nested Classes (Inner Classes) -  Local Inner Class
// In Java, we can write a class within a method and this will be a local type.
// Like local variables, the scope of the inner class is restricted within the method.
// A method-local inner class can be instantiated only within the method where the inner class is defined. 
// A local class has access to the members of its enclosing class.
// Local inner classes can extend an abstract class or can also implement an interface.
// A local inner class can be declared within a block. 
// This block can be either a method body, initialization block, for loop or even an if statement.
// public class OOPJ{
//               private int z= 5;
//               void Display(){
//                             class A{
//                                           void show(){
//                                                         System.out.println("hello");
//                                           }
//                                           void shownum(){
//                                                         System.out.println("Num : "+z);
//                                           }
//                             }
//                             var ob = new A();
//                             ob.show();
//                             ob.shownum();
//               }
//               public static void main(String[] args){
//                             var obj = new OOPJ();
//                             obj.Display();
//                             if(obj.z >= 0){
//                                           class B{
//                                                         void show() {System.out.println("Positive number");}
//                                           }
//                                           var ob2 = new B();
//                                           // A method-local inner class can be instantiated only within the method where the inner class is defined. 
//                                           ob2.show();
//                             }
//                             else System.out.println("Negative Number");
//               }
// }

// Non-Static Nested Classes (Inner Classes) -  Anonymous Inner Class
//  In Java, an anonymous inner class is a class without a name that is declared and instantiated them at the same time. 
//  These classes are often used when you need to create a class for a short duration, typically for overriding methods of a class or implementing interfaces.
// It is usually declared inside a method or a code block ,a curly braces ending with semicolon.
// • It is accessible only at the point where it is defined.
// • It does not have a constructor simply because it does not have a name and cannot be static.
// class A{
//               public void info(){
//                             System.out.println("A class");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             A obj = new A()
//                             {
//                                           public void info(){
//                                                         System.out.println("Anonymous Inner Class");
//                                           }        
//                             };
//                             obj.info();
//                             obj = new A()
//                             {
//                                           public void info(){
//                                                         System.out.println("New Anonymous Inner Class");
//                                           }        
//                             };
//                             obj.info();
//               }
// }

// Abstract and Anonymous Inner Class
// abstract class A{
//               public abstract void display();
//               public abstract void show();
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             A obj = new A()
//                             {
//                                           public void display(){
//                                                         System.out.println("Display Method of Anonymous Inner Class");
//                                           }
//                                           public void show(){
//                                                         System.out.println("Show Method of Anonymous inner class");
//                                           }
//                             };
//                             obj.display();
//                             obj.show();
//               }
// }

// Interface and Anonymous Inner Class
// interface A{
//               public abstract void display();
//               public void show();
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             A obj = new A()
//                             {
//                                           public void display(){
//                                                         System.out.println("Display Method of Anonymous Inner Class");
//                                           }
//                                           public void show(){
//                                                         System.out.println("Show Method of Anonymous inner class");
//                                           }
//                             };
//                             obj.display();
//                             obj.show();
//               }
// }

// Inner Class
// A nested class is called inner class and it has access to all members (fields,methods etc.) of outer class.
// class College{
//               String clgname = "REVA";
//               public void info(){
//                             System.out.println("CollegeName : "+clgname);
//               }
//               class Student{
//                             String name = "uday";
//                             public void info(){
//                                           System.out.println("College Name : "+clgname+"\tStudent Name :"+name);
//                             }
//               }
// }
// public class OOPJ {
//               public static void main(String[] args){
//                             College obj = new College();
//                             obj.info(); 
//                             College.Student obj1 = obj.new Student();    
//                             // If we make the class Student as static,then College.Student obj1 = new College.Student();  
//                             obj1.info();
//               }
// }




// Interfaces
// In Java, an interface is a collection of abstract methods (methods without a body) and constants (variables that are implicitly final and static).
// Any class that implements an interface must provide concrete implementations for all the methods declared in that interface.
// Multiple inheritence is not allowed in java. So we use the interfaces.
// import java.util.*;
// interface Name {
//               abstract String getname();
// }
// interface Age {
//               abstract int getage();
// }
// class Student implements Name, Age {
//               String name;
//               int age;
//               public String getname() {
//                             return name;
//               }
//               public int getage() {
//                             return age;
//               }
//               void info() {
//                             System.out.println("Name : " + name + "\tAge : " + age);
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Student s1 = new Student();
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter the name : ");
//                             s1.name = sc.next();
//                             System.out.println("Enter the age : ");
//                             s1.age = sc.nextInt();
//                             s1.info();
//               }
// }
//
//  Example-2
//
// interface A{
//               int a = 10 ;
//               void info();
//               void info1();
// }
// abstract class B implements A{
//               // If you fail to implement all the methods declared in the interface,then the class becomes abstract
//               public void info(){
//                             System.out.println("A : "+a);
//               }
// }
// class C extends B{
//               public void info1(){
//                             System.out.println("uday");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             // A obj = new B(){
//                             //               public void info1(){
//                             //                             System.out.println("uday");
//                             //               }
//                             // };
//                             A obj = new C();
//                             obj.info();
//                             System.out.println(obj.a);
//                             obj.info1();
//               }
// }
// 
// class - class         -> extends
// class - interface     -> implements
// interface - interface -> extends
//
// interface A{
//               public void info();
// }
// interface B{
//               public void info1();
// }
// interface C extends B{
//               // ....
// }
// class D implements A,C{
//               public void info(){
//                             System.out.println("uday");
//               }
//               public void info1(){
//                             System.out.println("kiran");
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             D obj = new D();
//                             obj.info();
//                             obj.info1();
//               }
// }

// Types of Interfaces
// 1.Normal - In normal interface, you can have any number of abstract methods, along with constant (final) fields and default or static methods.
// 2.Marker - An interface with no methods (or sometimes a marker interface may have methods with no implementation).Used to indicate that a class implementing the marker interface possesses some special behavior.
// 3.Functional Interface - Introduced in Java 8.A special type of interface that has only one abstract method (SAM - Single Abstract Method).Can have multiple default or static methods.



// Enumeration
// Enum (short for enumeration) in Java is a special data type that represents a fixed set of constants. 
// It is used when you know all possible values at compile time, like days of the week, directions, status codes, etc.
//
// enum Week{
//               SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY;
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Week w = Week.MONDAY;
//                             System.out.println(w);
//                             System.out.println(w.ordinal());
//                             Week[] obj = Week.values();
//                             for(Week x : obj){
//                                           System.out.println(x + " : "+ x.ordinal() );
//                             }
//                             System.out.println(obj[0]);
//               }
// }
// import java.util.Scanner;
// enum Status{
//               PENDING,FAILED,SUCCESS;
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter your status:");
//                             String st=sc.next().toUpperCase();        
//                             Status s;
//                             try {
//                                           s = Status.valueOf(st);
//                             } catch (IllegalArgumentException e) {
//                                           System.out.println("Invalid status input. Please enter PENDING, FAILED, or SUCCESS.");
//                                           return; 
//                             }
//                             if(s == Status.PENDING){
//                                           System.out.println("Do it fast");
//                             }
//                             else if(s == Status.FAILED){
//                                           System.out.println("Try again");
//                             }
//                             else {
//                                           System.out.println("Good");
//                             }
//               }
// }

// Enum Methods
// values() – Returns all constants
// valueOf(String name) – Returns enum constant by name
// ordinal() – Returns position (starting from 0)

// Enum class
// enum Alfa{
//               A,B,C,D;
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Alfa x = Alfa.A;
//                             System.out.println(x.getClass().getSuperclass());
//                             // enum is a class
//                             System.out.println(Alfa.class.isEnum());
//               }
// }
// enum Moblie{
//               Samsung(20000),Apple(100000),Nokia,Oppo(5000);
//               private int price;
//               Moblie(){
//                             this.price = 3000;
//               }
//               Moblie(int p){
//                             this.price = p;
//               }
//               public int getPrice() {
//                             return price;
//               }
//               public void setPrice(int price) {
//                             this.price = price;
//               }
// }
// public class OOPJ{
//               public static void main(String[] args) {
//                             Moblie [] m = Moblie.values();
//                             for(Moblie i :m ){
//                                           System.out.println("Name :"+i+"  Price : "+i.getPrice());
//                             }
//               }
// }

// Lambda Expression in Java
// we can use the  Lambda expressions to reduce the code
// Lambda Expression is a short and concise way to represent a method using an expression. 
// It is used primarily to implement functional interfaces (interfaces with a single abstract method).
// 
// @FunctionalInterface
// interface Mobile{
//               void playmusic();
// }
// interface Laptop{
//               void displayprice(int p);
// }
// interface A{
//               int add(int x,int y);
// }
// // class A implements Mobile{
// //               public void playmusic(){
// //                             System.out.println("Music playing in OPPO");
// //               }
// // }
// public class OOPJ{
//               public static void main(String[] args) {
//                             Mobile obj = ()->System.out.println("Music playing ");
//                             obj.playmusic();
//                             Laptop lpt = (int p ) -> System.out.println("Laptop price is : "+p);
//                             lpt.displayprice(50000);
//                             lpt = (p) -> System.out.println("Laptop price is : "+p);
//                             lpt.displayprice(40000);
//                             A obj1 = (int x, int y) ->  x+y;   // No need to mention return 
//                             int z = obj1.add(3,2);
//                             System.out.println(z);
//               }
// }

// Without Lambda vs With Lambda
// 
//🔸 Without Lambda (using anonymous class):
// interface MyInterface {
//     void sayHello();
// }
// public class Test {
//     public static void main(String[] args) {
//         MyInterface obj = new MyInterface() {
//             public void sayHello() {
//                 System.out.println("Hello from anonymous class!");
//             }
//         };
//         obj.sayHello();
//     }
// }
//
// 🔸 With Lambda:
// interface MyInterface {
//     void sayHello();
// }
// public class OOPJ {
//     public static void main(String[] args) {
//         MyInterface obj = () -> System.out.println("Hello from lambda!");
//         obj.sayHello();
//     }
// }
//
// ✅ Lambda with Parameters:
// interface Calculator {
//     int add(int a, int b);
// }
// public class OOPJ {
//     public static void main(String[] args) {
//         Calculator calc = (a, b) -> a + b;
//         System.out.println("Sum: " + calc.add(10, 20));
//     }
// }





// Exception Handling
// An exception is an unwanted or unexpected event that disrupts the normal flow of a program.
// An exception is an object that contains information about an error

// 🔹 Types of Errors
// Compile-time Errors – Syntax errors (caught by the compiler)
// Run-time Errors (Exceptions) – Errors that occur during execution

// 🔹 Types of Exceptions
// Checked	 -->  Checked at compile time -- IOException, SQLException
// Unchecked -->  Checked at runtime      -- ArithmeticException, NullPointerException

// Exception Hierarchy
// Object
// ├── Throwable
// │   ├── Exceptions
// │   │   ├── Checked Exceptions
// │   │   │   └── Example: I/O or Compile time Exception
// │   │   └── Unchecked Exceptions
// │   │       └── Example: Runtime or Null Pointer Exception
// │   └── Error
// │       ├── Virtual Machine Error
// │       └── Assertion Error etc

// Types of Exceptions
// 1. Arithmetic Exception -This occurs when an arithmetic operation is attempted with inappropriate operands
// public class OOPJ {
//               public static void main(String[]args){
//                             int i = 0;
//                             int j = 25;
//                             int x = 0;
//                             try{
//                                         x = j/i;  
//                             }
//                             catch(ArithmeticException e){
//                                           System.out.println("Arithmetic exception occured");
//                             }
//                             System.out.println(x);
//               }
// }
//  2. Array Index Out Of Bound Exception -This occurs when you try to access an array element with an index that is outside the valid range for the array.
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a[] = {1,2,3,4,5};
//                             try{
//                                           System.out.println(a[5]);
//                             }
//                             catch(ArrayIndexOutOfBoundsException e){
//                                           System.out.println("Array index out of bound exception occured");
//                             }
//                             System.out.println("uday");
//               }
// }
// 3. NullPointerException - It occurs when you try to use or access something that doesn't actually exist—it's like trying to use a tool, but the tool isn't there, so you can't use it.
// public class OOPJ{
//               public static void main(String[] args) {
//                             String str = null;
//                             int x = 0;
//                             try{
//                                           x = str.length();
//                             }
//                             catch(Exception e){
//                                           System.out.println("NullPointerException Occurred");
//                             }
//                             System.out.println(x);
//               }
// } 
//  4. NumberFormatException - This occurs when a method that parses a string into a numeric type encounters a string that cannot be parsed as a valid number.
// public class OOPJ {
//               public static void main(String[] args) {
//                             String a = "123uday";
//                             int b = 0;
//                             try{
//                                           b = Integer.parseInt(a);
//                             }
//                             catch(NumberFormatException e){
//                                           System.out.println("NumberFormatException Occurred");
//                             }
//                             System.out.println(b);
//               }
// }
// // 5. ClassCastException - This occurs when an attempt is made to cast an object to a class type to which it is not an instance.

//  Try with Multiple Catch in Java
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a = 5;
//                             int b = 25;
//                             int x = 0;
//                             int mat[] = new int[5];
//                             try{
//                                           x = b/a;
//                                           System.out.println(mat[7]);
//                                           System.out.println(mat[1]);
//                             }
//                             catch(ArithmeticException e){
//                                           System.out.println("Can not divide by zero ..Reason :"+e);
//                             }
//                             catch(ArrayIndexOutOfBoundsException e){
//                                           System.out.println("Array Index Out of Bounds .. Reason: "+e);
//                             }
//                             catch(Exception e){
//                                           System.out.println("Some other Exception.. Reason:"+e);
//                                           e.printStackTrace();
//                             }
//                             finally{
//                                           System.out.println("ehrdsg");
//                             }
//                             System.out.println(x);
//               }
// }


// throws vs. throw
// throws: Used in the method signature to declare exceptions that might be thrown.
// throw: Used to explicitly throw an exception object in the method body.

// Exception throw keyword in Java
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a = 26;
//                             int b = 25;
//                             int c = 0;
//                             int age = 14;
//                             if(age<18){
//                                           throw new ArithmeticException("Unable to vote");
//                                           // This exception is thrown before the try-catch block, so it will terminate the program unless handled (but here it is not handled, so the program will stop here).
//                                           // If you want to handle everything properly, wrap the age check in a try-catch block
//                             }
//                             else{
//                                           System.out.println("WELCOME TO VOTE");
//                             }
//                             try{
//                                           c = b/a;
//                                           if (c == 0){
//                                                         throw new ArithmeticException("\nPlease enter the denominator,that should be lesser than numerator");
//                                           }
//                             }
//                             catch(ArithmeticException e){
//                                           System.out.println("Error...Reason :"+e);
//                             }
//                             catch(Exception e){
//                                           System.out.println("Something went wrong.."+e);
//                             }
//                             System.out.println("end");
//               }
// }

// Use of throw
// class ThrowExcep 
// { 
//               static void fun() 
//               { 
//                             try
//                             { 
//                                           throw new NullPointerException("demo"); 
//                             } 
//                             catch(NullPointerException e) 
//                             { 
//                                           System.out.println("Caught inside fun()."); 
//                                           throw e; // rethrowing the exception 
//                             } 
//               } 
//  public static void main(String args[]) 
//  { 
//               try
//               { 
//                             fun(); 
//               } 
//               catch(NullPointerException e) 
//               { 
//                             System.out.println("Caught in main."); 
//               } 
//  } 
// } 

// Custom Exception in Java
// class UdayException extends RuntimeException{
//               UdayException(String string){
//                             super(string);
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a = 26;
//                             int b = 25;
//                             int c = 0;
//                             try{
//                                           c = b/a;
//                                           if (c == 0){
//                                                         throw new UdayException("\nPlease enter the denominator,that should be lesser than numerator");
//                                           }
//                             }
//                             catch(ArithmeticException e){
//                                           System.out.println("Error...Reason :"+e);
//                             }
//                             catch(Exception e){
//                                           System.out.println("Something went wrong..Reason: "+e);
//                             }
//                             System.out.println(c);
//               }
// }
// class InvalidAge extends Exception{
//               InvalidAge(String s){
//                             super(s);
//               }
// }
// public class OOPJ {
//               static void Age(int age) throws InvalidAge{
//                             if(age<18){
//                                           throw new InvalidAge("Minor");
//                             }
//                             else{
//                                           System.out.println("Major..valid...");
//                             }
//               }
//               public static void main(String[] args) {
//                             try {
//                                           Age(12);
//                             } catch (InvalidAge e) {
//                                           System.out.println(e);
//                             }
//               }
// }
// class InvalidAge extends Exception{
//               public InvalidAge(String s){
//                             super(s);
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             try {
//                                           throw new InvalidAge("uday");
//                             } catch (InvalidAge e) {
//                                           System.out.println(e);
//                                           System.out.println(e.getMessage());
//                             }
//               }
// }
// class MyException extends Exception 
// { 
// } 
// public class OOPJ { 
//               public static void main(String args[]) 
//               { 
//                             try
//                             { 
//                                           throw new MyException(); 
//                             } 
//                             catch (MyException ex) 
//                             { 
//                                           System.out.println("Caught"); 
//                                           System.out.println(ex);
//                                           System.out.println(ex.getMessage()); 
//                             } 
//               } 
// } 

// ClassNotFoundException
// public class OOPJ {
//               public static void main(String[] args) {
//                             try{
//                                           Class.forName("Uday");
//                             }
//                             catch(ClassNotFoundException e){
//                                           System.out.println("can't able to find the class. Reason: "+e);
//                             }
//                             System.out.println("uday");
//               }
// }

// Exception using throws in Java
// In Java, the throws keyword is used in a method signature to declare that the method may throw one or more types of exceptions. 
// It's a way of signaling to the calling code that the method might encounter certain exceptional conditions, and the calling code needs to handle those exceptions.
//  class A{
//                void info() throws ClassNotFoundException
//                {
//                              Class.forName("kiran");
//                }
//  }
//  public class OOPJ{
//                public static void main(String[] args) {
//                    A a = new A();
//                    try{
//                     a.info();
//                     }
//                     catch(ClassNotFoundException e){
//                         System.out.println("can't able to find the class. Reason: "+e);
//                         }
//                }
//  }
// public class OOPJ{
//               static void throwOne() throws IllegalAccessException {
//                             System.out.println("Inside throwOne.");
//                             throw new IllegalAccessException("demo");
//               }
//               public static void main(String args[]) {
//                             try {
//                                           throwOne();
//                             } catch (IllegalAccessException e) {
//                                           System.out.println("Caught " + e);
//                             }
//               }
// }
// import java.io.IOException;
// class I{
//               void A() throws IOException{
//                             throw new IOException("ioexception");
//               }
//               void B()throws IOException{
//                             A();
//               }
//               void C(){
//                             try{
//                                           B();
//                             }
//                             catch(Exception e){
//                                           System.out.println("Exception handled..");
//                             }
//               }
// }
// public class OOPJ{
//               public static void main(String[] args) {
//                             var ob = new I();
//                             ob.C();;
//               }
// }

// Nested try 
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a = 5;
//                             int b = 25;
//                             int x = 0;
//                             int mat[] = new int[5];
//                             try{
//                                           try{
//                                                      x = b/0;   
//                                           }
//                                           catch(ArithmeticException e){
//                                                         System.out.println("Can not divide by zero ..Reason :"+e);
//                                           }
//                                           System.out.println(mat[1]);
//                                           System.out.println(mat[7]);
//                             }
//                             catch(ArithmeticException e){
//                                           System.out.println("Can not divide by zero ..Reason :"+e);
//                             }
//                             catch(ArrayIndexOutOfBoundsException e){
//                                           System.out.println("Array Index Out of Bounds .. Reason: "+e);
//                             }
//                             catch(Exception e){
//                                           System.out.println("Some other Exception.. Reason:"+e);
//                             }
//                             finally{
//                                           System.out.println(mat[1]);
//                             }
//                             System.out.println(x);
//               }
// }

// rethrowing
// In Java, rethrowing an exception refers to catching an exception in a try-catch block and then throwing it again (or throwing a new exception) to propagate it up the call stack for further handling.
// public class OOPJ{ 
//               static void fun() { 
//                             try
//                             { 
//                                           throw new NullPointerException("demo"); 
//                             } 
//                             catch(NullPointerException e) 
//                             { 
//                                           System.out.println("Caught inside fun()."); 
//                                           throw e; // rethrowing the exception 
//                             } 
//               } 
//               public static void main(String args[]) { 
//                             try
//                             { 
//                                           fun(); 
//                             } 
//                             catch(NullPointerException e) 
//                             { 
//                                           System.out.println("Caught in main."); 
//                             } 
//               } 
// } 
// public class OOPJ {
//               public static void test1() throws Exception {
//                             System.out.println("The Exception in test1() method");
//                             throw new Exception("thrown from test1() method");
//               }
//               public static void test2() throws Throwable{
//                             try {
//                                           test1();
//                             } catch(Exception e) {
//                                           System.out.println("Inside test2() method");
//                                           throw e;
//                             }
//               }
//               public static void main(String[] args) throws Throwable{
//                             try {
//                                           test2();
//                             } catch(Exception e) {
//                                           System.out.println("Caught in main");
//                                           e.printStackTrace();
//                             }
//               }
// }

// Chained Exception
// Chained Exceptions allows to relate one exception with another exception, i.e one exception describes cause of another exception.
// This feature allows you to create a chain of exceptions, providing more information about the root cause of an issue.
// 
// Most exception classes in Java (like Exception, RuntimeException, etc.) provide constructors like:
// Exception(String message, Throwable cause)
// This allows you to pass the cause of the exception while creating a new one.
//
// class CustomException extends Exception {
//     public CustomException(String message, Throwable cause) {
//         super(message, cause); // Chaining the cause
//     }
// }
// public class ChainedExceptionDemo {
//     public static void main(String[] args) {
//         try {
//             method1();
//         } catch (CustomException e) {
//             System.out.println("Caught: " + e);
//             System.out.println("Original Cause: " + e.getCause());
//         }
//     }
//     static void method1() throws CustomException {
//         try {
//             int a = 10 / 0;  // Will throw ArithmeticException
//         } catch (ArithmeticException ae) {
//             // Chaining the original cause
//             throw new CustomException("Custom exception occurred", ae);
//         }
//     }
// }






// "Cosmic Super Class" in Java
// In Java, the "cosmic super class" is an informal nickname for: java.lang.Object
// Every class in Java implicitly inherits from Object, either directly or indirectly.
// It is at the top of the class hierarchy, making it the "parent of all classes".
// Hence, it is referred to as the "cosmic" or universal superclass.
//
// class A{
// }
// public class  OOPJ          
// {
//               public static void main(String[] args) 
//               {
//                            A ob = new A();
//                            System.out.println(ob.toString());  // toString() comes from Object
//               }
//               // Even though A doesn’t extend any class explicitly, it automatically extends Object.
// }
//
// 🔹 Important Methods in Object Class
// Method	Description
// toString()	Returns a string representation of the object
// equals()	Compares two objects for equality
// hashCode()	Returns a hash code for the object
// getClass()	Returns the runtime class of the object

// Wrapper Class in Java
// Wrapper classes in Java are used to wrap (or box) primitive data types into objects.
// Java is an object-oriented language, but primitive types like int, char, float are not objects. 
// Wrapper classes allow these primitive values to be used as objects.
// Required when working with collections (like ArrayList, HashMap) which store objects, not primitives.
// 
// ✅ Primitive Types vs Wrapper Classes
// Primitive 	Wrapper
// byte	Byte
// short	Short
// int	Integer
// long	Long
// float	Float
// double	Double
// char	Character
// boolean	Boolean
//
// 🔹 Useful Methods in Wrapper Classes
// Class	Useful Method Examples
// Integer	parseInt(String), intValue(), compareTo()
// Double	parseDouble(String), isNaN()
// Boolean	parseBoolean(String), booleanValue()
// Character	isLetter(), isDigit(), toUpperCase()
//
// public class OOPJ{
//               public static void main(String []args){
//                             int a = 8;
//                             Integer b = new Integer(a); // boxing         -- > Integer has been deprecated, so use Integer.valueOf(int) or autoboxing
//                             Integer c = a;              // Auto-boxing
//                             int num = c.intValue();     // unboxing
//                             int num1 = c;               // Auto-unboxing
//                             System.out.println(b);
//                             System.out.println(c);
//                             System.out.println(num);  
//                             System.out.println(num1);
//                             // We can convert the number in type String to the integer type using the Wrapper class 'Integer'
//                             String str = "112";
//                             int x = Integer.parseInt(str);
//                             System.out.println(x);
//                             int y = 3104;
//                             String z = Integer.toString(y);
//                             System.out.println(z);
//               }
// }

// Autoboxing 
// public class OOPJ{
//               public static void main(String[] args) {
//                             int a = 5;
//                             Integer b = Integer.valueOf(a);    //converting int into Integer explicitly
//                             Integer c = a;    //autoboxing, now compiler will add Integer.valueOf(a) internally 
//                             System.out.println(a);
//                             System.out.println(b);
//                             System.out.println(c);
//                             System.out.println(a==b);
//                             System.out.println(a==c);
//               }
// }

// Auto unboxing
// public class OOPJ {
//               public static void main(String[] args) {
//                             int a =5;
//                             Integer b =Integer.valueOf(a);      // Boxing
//                             int c = b;                          // Auto unboxing
//                             System.out.println(c);
//                             int d = b.intValue();               // Unboxing
//                             System.out.println(d);
//               }
// }







// Vehicle Details Example
// import java.util.Scanner;
// class vehicles {
//               int vnum;
//               String brand;
//               int speed;
// }
// class car extends vehicles {
//               int numSeats;
//               String feulType;
//               car(int vnum, String brand, int speed, int numSeats, String feulType) {
//                             this.vnum = vnum;
//                             this.brand = brand;
//                             this.speed = speed;
//                             this.numSeats = numSeats;
//                             this.feulType = feulType;
//               }
//               void info() {
//                             System.out.println("Vehicle Number : " + vnum + "\nBrand : " + brand + "/nSpeed : ");
//               }
// }
// class Truck extends vehicles {
//               int loadCapacity;
//               int numOfAxles;
//               Truck(int vnum, String brand, int speed, int loadCapacity, int numOfAxles) {
//                             this.vnum = vnum;
//                             this.brand = brand;
//                             this.speed = speed;
//                             this.loadCapacity = loadCapacity;
//                             this.numOfAxles = numOfAxles;
//               }
//               void info() {
//                             System.out.println("Vehicle Number : " + vnum + "\nBrand : " + brand + "/nSpeed : " + speed
//                                                         + "\nLoad Capacity : " + loadCapacity + "\nNumber of Axles : "
//                                                         + numOfAxles);
//               }
// }
// class EV extends vehicles {
//               int batteryCapacity;
//               int ChargingTime;
//               EV(int vnum, String brand, int speed, int batteryCapacity, int ChargingTime) {
//                             this.vnum = vnum;
//                             this.brand = brand;
//                             this.speed = speed;
//                             this.batteryCapacity = batteryCapacity;
//                             this.ChargingTime = ChargingTime;
//               }
//               void info() {
//                             System.out.println("Vehicle Number : " + vnum + "\nBrand : " + brand + "\nSpeed : " + speed
//                                                         + "\nBattery Capacity : " + batteryCapacity
//                                                         + "\nCharging Time : " + ChargingTime);
//               }
// }
// public class OOPJ {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.print("Enter the vehicle number : ");
//                             int vnum = sc.nextInt();
//                             System.out.print("Enter the brand : ");
//                             String brand = sc.next();
//                             System.out.print("Enter the speed : ");
//                             int speed = sc.nextInt();
//                             System.out.print("Enter the vehicle type(0 for car;1 for truck;2 for EV) : ");
//                             int choice = sc.nextInt();
//                             switch (choice) {
//                                           case 0:
//                                                         System.out.print("Enter the number of seats : ");
//                                                         int numSeats = sc.nextInt();
//                                                         System.out.print("Enter the feul type : ");
//                                                         String feulType = sc.next();
//                                                         car c = new car(vnum, brand, speed, numSeats, feulType);
//                                                         System.out.println("Car Details:");
//                                                         c.info();
//                                                         break;
//                                           case 1:
//                                                         System.out.print("Enter the load capacity : ");
//                                                         int loadCapacity = sc.nextInt();
//                                                         System.out.print("Enter the number of axles : ");
//                                                         int numOfAxles = sc.nextInt();
//                                                         Truck t = new Truck(vnum, brand, speed, loadCapacity,numOfAxles);
//                                                         System.out.println("Truck Details :");
//                                                         t.info();
//                                                         break;
//                                           case 2:
//                                                         System.out.print("Enter the battery capacity : ");
//                                                         int batteryCapacity = sc.nextInt();
//                                                         System.out.print("Enter the charging time : ");
//                                                         int ChargingTime = sc.nextInt();
//                                                         EV e = new EV(vnum, brand, speed, batteryCapacity,ChargingTime);
//                                                         System.out.println("EV Details :");
//                                                         e.info();
//                                                         break;
//                                           default:
//                                                         break;
//                             }
//                             sc.close();
//               }
// }




