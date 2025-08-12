package Lab;

import java.util.Scanner;

// public class LabPrac {
// int feet, inches;
// public void Read() {
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the distance in feet : ");
// feet = sc.nextInt();
// System.out.print("Enter the distance in inches : ");
// inches = sc.nextInt();
// }
// public void Display() {
// System.out.println("Sum of two Distances -> feet : " + feet + " Inches : " +
// inches);
// }
// public void Add(LabPrac D1, LabPrac D2) {
// inches = D1.inches + D2.inches;
// feet = D1.feet + D2.feet + (inches / 12);
// inches = inches % 12;
// }
// public static void main(String[] args) {
// var d1 = new LabPrac();
// var d2 = new LabPrac();
// System.out.println("Enter the first Distence : ");
// d1.Read();
// System.out.println("Enter the Second Distance : ");
// d2.Read();
// var d3 = new LabPrac();
// d3.Add(d1, d2);
// d3.Display();
// }
// }

// import java.util.*;
// public class LabPrac {
// static int fact(int n) {
// if (n == 1 || n == 0) {
// return 1;
// } else {
// return n * fact(n - 1);
// }
// }
// static int npr(int n, int r) {
// if (r == 0) {
// return 1;
// } else {
// return (fact(n) / fact(n - r));
// }
// }
// static int ncr(int n, int r) {
// if (r == 0 || r == n) {
// return 1;
// } else {
// return fact(n) / (fact(n - r) * fact(r));
// }
// }
// public static void main(String[] args) {
// int ch, n, r;
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter your choice (0 for npr and 1 for ncr) : ");
// ch = sc.nextInt();
// System.out.println("Enter n : ");
// n = sc.nextInt();
// System.out.println("Enter r : ");
// r = sc.nextInt();
// switch (ch) {
// case 0:
// if (n >= r) {
// System.out.println("npr : " + npr(n, r));
// } else {
// System.out.println("Invalid input");
// }
// break;
// case 1:
// if (n >= r) {
// System.out.println("ncr : " + ncr(n, r));
// } else {
// System.out.println("Invalid INput");
// }
// break;
// default:
// System.out.println("INVALID INPUT ENTERED ");
// }
// }
// }

// import java.util.*;
// class BankDetails {
// private String accno, name, acctype;
// private long balance;
// Scanner sc = new Scanner(System.in);
// public void openAcc() {
// System.out.print("Enter the Account number : ");
// accno = sc.next();
// System.out.print("Enter the Account holder name : ");
// name = sc.next();
// System.out.print("Enter the account type : ");
// acctype = sc.next();
// System.out.print("Enter the Balance : ");
// balance = sc.nextLong();
// }
// public void Display() {
// System.out.println("Account Number : " + accno);
// System.out.println("Account holder Name : " + name);
// System.out.println("Account type : " + acctype);
// System.out.println("Balance : " + balance);
// }
// public void Deposit() {
// System.out.println("Enter the amount to deposit : ");
// long amt = sc.nextLong();
// balance = balance + amt;
// System.out.println("Successfully Deposited\nBalance : RS." + balance);
// }
// public void Withdraw() {
// System.out.println("Enter the amount to withdraw : ");
// long amt = sc.nextLong();
// if (amt > balance) {
// System.out.println("Insufficient Balance ! \nPlease try again later.");
// } else {
// balance = balance - amt;
// System.out.println("Amount is successfully withdrawn.\nRemaining Balance :
// RS."
// + balance);
// }
// }
// public boolean Search(String acno) {
// if (accno.equals(acno)) {
// Display();
// return true;
// } else
// return false;
// }
// }
// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the number of customers do you want to enter :");
// int n = sc.nextInt();
// BankDetails A[] = new BankDetails[n];
// for (int i = 0; i < A.length; i++) {
// A[i] = new BankDetails();
// System.out.println("Enter Customer - " + (i + 1) + " Details :");
// A[i].openAcc();
// }
// int ch;
// do {
// System.out.println("***Banking System***");
// System.out.println("1.Search by account number");
// System.out.println("2.Deposit");
// System.out.println("3.Withdraw");
// System.out.println("4.Display");
// System.out.println("5.Exit");
// System.out.println("Enter your choice :");
// ch = sc.nextInt();
// switch (ch) {
// case 1:
// System.out.println("Enter the account number to search : ");
// String acc = sc.next();
// boolean found = false;
// for (int i = 0; i < A.length; i++) {
// found = A[i].Search(acc);
// if (found) {
// break;
// }
// }
// if (!found) {
// System.out.println("Account not found..");
// }
// break;
// case 2:
// System.out.println("Enter the account number :");
// acc = sc.nextLine();
// found = false;
// for (int i = 0; i < A.length; i++) {
// found = A[i].Search(acc);
// if (found) {
// A[i].Deposit();
// break;
// }
// }
// if (!found) {
// System.out.println("Account not found..");
// }
// break;
// case 3:
// System.out.println("Enter the account number : ");
// acc = sc.nextLine();
// found = false;
// for (int i = 0; i < A.length; i++) {
// found = A[i].Search(acc);
// if (found) {
// A[i].Withdraw();
// break;
// }
// }
// if (!found) {
// System.out.println("Account not found..");
// }
// break;
// case 4: System.out.println("Displaying all accounts ");
// for (int i = 0; i < A.length; i++) {
// System.out.println("Customer - "+ (i + 1));
// A[i].Display();
// }
// break;
// case 5:
// System.out.println("See you soon...");
// break;
// }
// } while (ch != 5);
// }
// }

// import java.util.*;
// public class LabPrac {
// public static String DecimalToBinary(int decimal) {
// if (decimal == 0) {
// return "0";
// }
// StringBuilder binary = new StringBuilder();
// while (decimal > 0) {
// int rem = decimal % 2;
// binary.insert(0, rem);
// decimal = decimal / 2;
// }
// return binary.toString();
// }
// public static String AddBinary(String s1, String s2) {
// StringBuilder res = new StringBuilder();
// int i = s1.length() - 1;
// int j = s2.length() - 1;
// int carry = 0;
// while (i >= 0 || j >= 0 || carry > 0) {
// int digit1 = i >= 0 ? s1.charAt(i--) - '0' : 0;
// int digit2 = j >= 0 ? s2.charAt(j--) - '0' : 0;
// int sum = digit1 + digit2 + carry;
// res.insert(0, sum % 2);
// carry = sum / 2;
// }
// return res.toString();
// }
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the first Decimal number :");
// int a = sc.nextInt();
// System.out.println("Enter the second decimal number :");
// int b = sc.nextInt();
// String s1 = DecimalToBinary(a);
// String s2 = DecimalToBinary(b);
// System.out.println("Binary representation of " + a + " is : " + s1);
// System.out.println("Binary representation of " + b + " is : " + s2);
// String Sum = AddBinary(s1, s2);
// System.out.println("Sum of two Binary Numbers is : " + Sum);
// }
// }

// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the number of rows:");
// int m = sc.nextInt();
// System.out.println("Enter the number of columns :");
// int n = sc.nextInt();
// int A[][] = new int[m][n];
// System.out.println("Enter the elements of the matrix :");
// for (int i = 0; i < m; i++) {
// for (int j = 0; j < n; j++) {
// A[i][j] = sc.nextInt();
// }
// }
// System.out.println("Entered Matrix :");
// for (int i = 0; i < m; i++) {
// for (int j = 0; j < n; j++) {
// System.out.print(A[i][j] + " ");
// }
// System.out.println();
// }
// int size = m * n;
// int count = 0, sum = 0;
// for (int i = 0; i < m; i++) {
// for (int j = 0; j < n; j++) {
// if (A[i][j] == 0) {
// count++;
// } else {
// sum = sum + A[i][j];
// }
// }
// }
// if (count > (size / 2)) {
// System.out.println("It is a Sparse matrix and the Sum is : " + sum);
// } else {
// System.out.println("It is not a Sparse Matrix");
// }
// }
// }

// class Balance extends Exception {
// String message;
// public Balance(String msg) {
// this.message = msg;
// }
// public String toString() {
// return message;
// }
// }
// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the amount to deposit :");
// int bal = sc.nextInt();
// System.out.println("Enter the amount to withdrawl :");
// int amt = sc.nextInt();
// try {
// if (amt > bal) {
// throw new Balance("Insufficient balance!");
// } else {
// bal = bal - amt;
// System.out.println("Succussfully withdrawn..Current Balance : "
// + bal);
// }
// } catch (Balance e) {
// e.printStackTrace();
// }
// }
// }

// abstract class Bank {
// public double CalculateEmi(double principal, int duration, double
// rateofinterest) {
// double monthlyinterestrate = rateofinterest / 1200;
// double emi = (principal * monthlyinterestrate)
// / (1 - Math.pow(1 + monthlyinterestrate, -duration));
// return emi;
// }
// }
// class HDFC extends Bank {
// }
// class SBI extends Bank {
// }
// class IDFC extends Bank {
// }
// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the principal amount :");
// double principal = sc.nextDouble();
// System.out.println("Enter the number of months :");
// int duration = sc.nextInt();
// System.out.println("Enter the interest rate for HDFC Bank : ");
// double rateofInterestHDFC = sc.nextDouble();
// System.out.println("Enter the interest rate for SBI Bank : ");
// double rateofInterestSBI = sc.nextDouble();
// System.out.println("Enter the interest rate for IDFC Bank : ");
// double rateofInterestIDFC = sc.nextDouble();
// var hdfc = new HDFC();
// var sbi = new SBI();
// var idfc = new IDFC();
// double emihdfc = hdfc.CalculateEmi(principal, duration, rateofInterestHDFC);
// double emisbi = sbi.CalculateEmi(principal, duration, rateofInterestSBI);
// double emiidfc = idfc.CalculateEmi(principal, duration, rateofInterestIDFC);
// System.out.println("Monthly EMI (SBI) :" + emisbi);
// System.out.println("Monthly EMI (HDFC) : " + emihdfc);
// System.out.println("Monthly EMI (IDFC) : " + emiidfc);
// }
// }

// import java.io.BufferedReader;
// import java.io.InputStreamReader;
// import java.io.IOException;
// public class LabPrac {
// BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
// String sentence, reverse;
// int size;
// LabPrac() {
// sentence = "";
// reverse = "";
// size = 0;
// }
// void ReadSentence() throws IOException {
// System.out.println("Enter the Sentence :");
// sentence = br.readLine();
// size = sentence.length();
// if (sentence.charAt(size - 1) != '.') {
// sentence = sentence + ".";
// size++;
// }
// }
// void Exfirstlast() {
// String s1 = "";
// char ch;
// for (int i = 0; i < size; i++) {
// ch = sentence.charAt(i);
// if (ch != ' ' && ch != '.') {
// s1 = s1 + ch;
// } else {
// int l = s1.length();
// for (int j = 0; j < l; j++) {
// if (j == 0) {
// ch = s1.charAt(l - 1);
// } else if (j == (l - 1)) {
// ch = s1.charAt(0);
// } else {
// ch = s1.charAt(j);
// }
// reverse = reverse + ch;
// }
// reverse = reverse + " ";
// s1 = "";
// }
// }
// }
// void Display() {
// System.out.println("Original Sentence : " + sentence);
// System.out.println("Updated Sentence : " + reverse);
// }
// public static void main(String[] args) {
// var ob = new LabPrac();
// try {
// ob.ReadSentence();
// } catch (IOException e) {
// e.printStackTrace();
// }
// ob.Exfirstlast();
// ob.Display();
// }
// }

// import java.util.HashMap;
// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the first String :");
// String s1 = sc.nextLine();
// System.out.println("Enter the second String :");
// String s2 = sc.nextLine();
// s1 = s1.toLowerCase().replace(" ", "");
// s2 = s2.toLowerCase().replace(" ", "");
// HashMap<Character, Integer> hmap1 = new HashMap<Character, Integer>();
// HashMap<Character, Integer> hmap2 = new HashMap<Character, Integer>();
// char arr1[] = s1.toCharArray();
// char arr2[] = s2.toCharArray();
// for (int i = 0; i < arr1.length; i++) {
// if (hmap1.get(arr1[i]) == null) {
// hmap1.put(arr1[i], 1);
// } else {
// Integer a = (int) hmap1.get(arr1[i]);
// hmap1.put(arr1[i], ++a);
// }
// }
// for (int j = 0; j < arr2.length; j++) {
// if (hmap2.get(arr2[j]) == null) {
// hmap2.put(arr2[j], 1);
// } else {
// Integer b = (int) hmap2.get(arr2[j]);
// hmap2.put(arr2[j], ++b);
// }
// }
// if (hmap1.equals(hmap2)) {
// System.out.println("The two Strings are Anagrams..");
// } else {
// System.out.println("The two Strings are not Anagrams..");
// }
// }
// }

// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.ObjectInputStream;
// import java.io.ObjectOutputStream;
// import java.io.Serializable;
// class Person implements Serializable {
// String name;
// int id;
// public Person(String name, int id) {
// this.name = name;
// this.id = id;
// }
// }
// class Student extends Person {
// String branch;
// int fee;
// public Student(String name, int id, String branch, int fee) {
// super(name, id);
// this.branch = branch;
// this.fee = fee;
// }
// }
// public class LabPrac {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// try {
// System.out.println("Enter the Student ID :");
// int id = sc.nextInt();
// System.out.println("Enter the Student name :");
// String name = sc.next();
// System.out.println("Enter the Branch: ");
// String branch = sc.next();
// System.out.println("Enter the Fee :");
// int fees = sc.nextInt();
// Student s = new Student(name, id, branch, fees);
// ObjectOutputStream out = new ObjectOutputStream(
// new FileOutputStream("f.txt"));
// out.writeObject(s);
// out.flush();
// out.close();
// System.out.println("Serialization process success");
// } catch (Exception e) {
// e.printStackTrace();
// }
// try {
// ObjectInputStream in = new ObjectInputStream(new FileInputStream("f.txt"));
// Student s1 = (Student) in.readObject();
// System.out.println("After Deserialization :");
// System.out.println("Name : " + s1.name + " ID: " + s1.id + " Branch : "
// + s1.branch + " Fee: " + s1.fee);
// in.close();
// } catch (Exception e) {
// e.printStackTrace();
// }
// }
// }
