
// public class Strings {
//               public static void main(String[] args){
//                             String str="uk";
//                             System.out.println(str);
//               }
// }


// // Strings are Immutable(we cannot modify the strings)
//  In Java, strings are immutable, which means that once a string object is created, its value cannot be changed.
//  If you try to modify the content of a string, a new string object is created instead of modifying the existing one.
// public class Main {
//            public static void main(String[] args) {
//            String str1 = "Hello";
//            str1 = "uday";
//            System.out.println(str1);
// }
// }
// First Assignment: String str1 = "Hello";
// When the line String str1 = "Hello"; is executed, a string literal "Hello" is created in the String Pool (a special area in the heap memory for storing string literals).
// The reference variable str1 is created and points to the "Hello" object in the string pool.
// Second Assignment: str1 = "uday";
// When the line str1 = "uday"; is executed, a new string literal "uday" is created in the string pool (assuming "uday" does not already exist in the pool).
// The reference variable str1 is updated to point to the new "uday" object in the string pool.
// The "Hello" object is no longer referenced by str1. Since strings are immutable in Java and "Hello" is in the string pool, it remains in memory and is eligible for reuse if another reference to "Hello" is created elsewhere. 
// If no other references exist, it may eventually be garbage collected if the string pool is cleared (though string pool behavior depends on the JVM implementation).
// 
// In the code String str1 = "Hello";, str1 is a reference variable, and it refers to a String object.
// The actual String object is created in the string pool, and str1 holds a reference to that object.
// When you declare a string using a literal, as in "Hello", Java checks if an equivalent string already exists in the string pool.
// If it does, the existing object is reused; otherwise, a new String object is created in the pool.


// // Strings - taking input from the user
// sc.nextLine() - Entire line (including spaces)	
// sc.next() - Single token (stops at whitespace)
// public class Main{
// public static void main(String[] args){
// String a = "uday";
// System.out.println(a);
// }
// }
// import java.util.*;
// public class Main {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter full name :");
// String fullname = sc.next();
// System.out.println(fullname);
// }
// }
// import java.util.*;
// public class Main {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter full name :");
// String fullname = sc.nextLine();
// System.out.println(fullname);
// }
// }

// // Concatenate strings
// public class Strings{
// public static void main(String [] args){
// String fname = "uday";
// String sname = "kiran";
// String fullname = fname + " " +sname;
// System.out.println(fullname);
// for(int i = 0; i<fullname.length() ; i++){
// System.out.println(fullname.charAt(i));
// }
// }
// }

// // // String compare using .compareTo()
// public class Strings{
// public static void main(String [] args){
// String a = "uday";
// String b = "vjay";
// if(a.compareTo(b)==0){
// System.out.println("Strings are equal");
// }
// else{
// System.out.println("Strings are not equal");
// if(a.compareTo(b)>0){
// System.out.println("String a is greater");
// }
// else{
// System.out.println("String b is greater");
// }
// }
// }
// }

// // // substrings and split function
// public class Main{
// public static void main(String[] args){
// String a = "I love you";
// System.out.println(a.substring(2,a.length()));
// System.out.println(a.substring(2,6));
// System.out.println(a.substring(2));
// System.out.println(a.length());
// String[] words = a.split(" "); // It splits the string when it encounter " ".
// for(String s : words){
// System.out.println(s);
// }
// }
// }

// // Mutable Objects:
//  Mutable objects, on the other hand, allow their state to be modified after creation.
// An example of a mutable object is StringBuilder or StringBuffer. These classes provide methods to modify the content of the underlying string.
// StringBuilder and StringBuffer are both classes in Java that represent mutable sequences of characters.
// They are designed to provide an efficient way to manipulate strings when frequent modifications are required.

// // setCharAt function
// public class Strings{
// public static void main(String[] args){
// StringBuilder sb = new StringBuilder("uday");
// System.out.println(sb.charAt(0));
// sb.setCharAt(0,'A');
// sb.setCharAt(1,'j');
// System.out.println(sb);
// }
// }

// // Appending and inserting
// public class Strings{
// public static void main(String[] args){
// StringBuilder Name = new StringBuilder();
// Name.append("Uday ");
// Name.append("Kiran");
// Name.insert(0,"Gaduputi ");
// System.out.println(Name);
// }
// }

// // Deleting and Replacing
// public class Strings{
// public static void main(String[] args){
// StringBuilder Name = new StringBuilder("Gaduputi Uday Kiran");
// Name.delete(0,9);
// System.out.println(Name);
// Name.replace(5,10,"Gaduputi");
// System.out.println(Name);
// }
// }

// // String Operations
// public class Strings {
// public static void main(String[] args) {
// String str = "uday kiran tebfid re";
// String str1 = "kiran";
// // System.out.println(str.contains(str1));
// // System.out.println(str.equals(str1));
// StringBuilder sb = new StringBuilder("uday");
// // sb.reverse();
// // System.out.println(sb);
// // sb.reverse();
// // System.out.println(sb);
// // sb.append("kiran");
// // System.out.println(sb);
// // sb.append(5);
// // System.out.println(sb);
// // System.out.println(sb.capacity());     // Returns the current capacity of the StringBuilder or StringBuffer, i.e., the total number of characters it can hold without needing to allocate additional memory
// // System.out.println(sb.getClass());
// // sb.ensureCapacity(100);
// // System.out.println(sb.indexOf("k"));
// // System.out.println(sb.isEmpty());
// }
// }

// // Split function
// Supports single delimiter or regex pattern.
// Returns a String[] array of all tokens.
// 
// public class Main{
// public static void main(String args[]){
// String s1="REVA University best educational institute";
// String[] words=s1.split(" ");
// for(String w:words)
// {
// System.out.println(w);
// }
// }
// }
// public class Strings{
// public static void main(String args[]){
// String s1="REVA University best educational institute";
// String[] words=s1.split(" ",4);
// for(String w:words)
// {
// System.out.println(w);
// }
// }
// }

// // Stringtokenizer class
// It provides a way to break a string into tokens based on a specified set of delimiters.
// The primary purpose of the StringTokenizer class in Java is to facilitate the parsing of strings by breaking them into tokens.
// Tokens are individual components or words within the original string, and the StringTokenizer class provides a convenient way to extract these tokens based on specified delimiters (characters that separate the tokens).
// Supports single or multiple delimiters (as a set of characters).
// Returns tokens via nextToken() method.
// 
// Methods:
// hasMoreTokens(): Checks if there are more tokens to process.
// nextToken(): Returns the next token.
// countTokens(): Returns the number of tokens remaining.
//
// Syntax : StringTokenizer st = new StringTokenizer(String str, String delim, boolean returnDelims);
// String str: The input string to be tokenized.
// String delim: A string specifying the delimiter(s) used to split str.
// boolean returnDelims: A boolean indicating whether delimiters should be returned as tokens.
// 
// import java.util.StringTokenizer;
// public class Strings{
// public static void main (String []args) {
//               String str = "I ,LOVE ,YOU";
//               StringTokenizer st = new StringTokenizer(str, ",",false);
//               System.out.println(st.countTokens());
//               // boolean hasMoreTokens(): Returns true if there are more tokens in thestring, otherwise false.
//               System.out.println(st.hasMoreTokens());
//               // System.out.println(st.nextToken());
//               // System.out.println(st.nextToken());
//               // System.out.println(st.nextToken());
//               while(st.hasMoreTokens()){
//                             System.out.println(st.nextToken());
//               }
// }
// }




