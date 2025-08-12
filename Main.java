
// // // Print the details
// import java.util.*;
// public class Main {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.print("Enter the name:");
//                             String name = sc.nextLine();
//                             System.out.print("Enter the age");
//                             int age = sc.nextInt();
//                             System.out.println("Name:" + name);
//                             System.out.println("Age:" + age);
//               }
// }

// // if else
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the age");
// int age = sc.nextInt();
// if(age<18)
// {
// System.out.println("MINOR");
// }
// else{
// System.out.println("ADULT");
// }
// }
// }

// // Even or Odd
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the number:");
// int a = sc.nextInt();
// if(a%2==0){
// System.out.println("Even");
// }
// else{
// System.out.println("Odd");
// }
// }
// }

// // Greatest of two numbers
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// System.out.println("Enter the two numbers:");
// Scanner sc = new Scanner(System.in);
// int a = sc.nextInt();
// int b = sc.nextInt();
// if(a==b){
// System.out.println("Equal");
// }
// else if(a>b){
// System.out.println("A is greater");
// }
// else{
// System.out.println("B is greater");
// }
// }
// }

// // Simple Calculator
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the first number:");
// int a = sc.nextInt();
// System.out.print("Enter the second number:");
// int b = sc.nextInt();
// System.out.print("Enter the operator:");
// char op = sc.next().charAt(0);
// switch(op){
// case'+':
// System.out.println("sum: "+(a+b));
// break;
// case'-':
// System.out.println("Difference: "+(a-b));
// break;
// case'*':
// System.out.println("Product: "+(a*b));
// break;
// case'/':
// if(b!=0){
// System.out.println("Division: "+(a/b));
// break;
// }
// else{
// System.out.println("Division with 0 is not possible");
// break;
// }
// default:
// System.out.println("Invalid data entered");
// break;
// }
// }
// }

// // For loop
// public class Main{
// public static void main(String[] args){
// for(int i=0;i<=10;i++){
// System.out.println(i);
// }
// }
// }

// // While loop
// public class Main{
// public static void main(String[] args){
// int i=0;
// while(i<=10){
// System.out.println(i);
// i++;
// }
// }
// }

// // Do While
// public class Main {
// public static void main(String[] args) {
// int i = 0;
// do {
// System.out.println(i);
// i=i+1;
// } while (i <= 10);
// }
// }

// // // Difference between While and Do while
// public class Main{
// public static void main(String[] args){
// int i=5;
// while(i<3){
// System.out.println("uday");
// i++;
// }
// do{
// System.out.println("uday");
// i++;
// }while(i<3);
// }
// }

// // Print n natural numbers
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// System.out.print("Enter the number:");
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// for(int i=1 ; i<=n ; i++){
// System.out.println(i);
// }
// }
// }

// // Print the sum of n natural numbers
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// System.out.print("Enter the number:");
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// int sum = 0;
// for(int i=1 ; i<=n ; i++){
// sum += i;
// }
// System.out.println(sum);
// }
// }

// // // Print nth multiplication table
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// System.out.print("Enter the number:");
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// for(int i=1 ; i<=10 ; i++){
// System.out.println(n+"x"+i+" = "+(n*i));
// sc.close();
// }
// }
// }

// // // // Print patterns
// public class Main{
// public static void main(String[] args){
// for(int i=1 ; i<=4 ; i++){
// System.out.println();
// for(int j=1 ; j<=5 ; j++){
// System.out.print("* ");
// }
// }
// }
// }

// // Hallow Rectangle
// public class Main {
//               public static void main(String[] args){
//                             for(int i=1;i<=4;i++){
//                                           System.out.println();
//                                           for(int j=1;j<=6;j++){
//                                                         if(i==1 || i==4 ||(i==2 && j==1) || (i==2 && j==6) || (i==3 && j==1) || (i==3 && j==6)){
//                                                                       System.out.print("* ");
//                                                         }
//                                                         else{
//                                                                       System.out.print("  ");
//                                                         }    
//                                           }
//                             }
//               }
// }

// // Print patterns
// public class Main{
// public static void main(String[] args){
// for(int i=1 ; i<=4 ; i++){
// for(int j=1 ; j<=i ; j++){
// System.out.print("* ");
// }
// System.out.println();
// }
// }
// }

// // patterns
// public class Main{
// public static void main(String[] args){
// for(int i=4 ; i>=1 ; i--){
// for(int j=1 ; j<=i ; j++){
// System.out.print("* ");
// }
// System.out.println();
// }
// }
// }

// // Functions
// import java.util.Scanner;
// public class Main{
// public static void printName(String name){
// System.out.println("Name: "+name);
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the name:");
// String n = sc.nextLine();
// printName(n);
// }
// }

// // Functions to find sum
// import java.util.Scanner;
// public class Main{
// public static int add(int x,int y){
// return x+y;
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the two numbers");
// int a = sc.nextInt();
// int b = sc.nextInt();
// int sum = add(a,b);
// System.out.println("SUM: "+sum);
// }
// }

// // Function to find factorial
// import java.util.Scanner;
// public class Main {
// public static int printFact(int n) {
// if(n<0){
// System.out.println("Invalid data entered");
// return 0 ;
// }
// else{
// int fact = 1;
// for (int i = 1; i <= n; i++) {
// fact *= i;
// }
// return fact;
// }
// }
// public static void main(String[] args) {
// System.out.print("Enter the Number to find Factorial:");
// Scanner s = new Scanner(System.in);
// int a = s.nextInt();
// int f = printFact(a);
// System.out.println("Factorial = " + f);
// }
// }

// // Average function
// import java.util.*;
// public class Main{
// public static double avgValue(double x ,double y , double z){
// return (x+y+z)/3;
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter three numbers");
// double a = sc.nextDouble();
// double b = sc.nextDouble();
// double c = sc.nextDouble();
// double avg = avgValue(a,b,c);
// System.out.println("Average : "+avg);
// }
// }

// // sum of n odd numbers
// import java.util.Scanner;
// public class Main {
// public static int sumOdd(int x) {
// int sum = 0;
// for (int i = 1; i <= x; i++) {
// if (i % 2 != 0) {
// sum += i;
// }
// }
// return sum;
// }
// public static void main(String[] args) {
// System.out.println("Enter the number:");
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// int z = sumOdd(n);
// System.out.println("Sum of odd numbers from 1 to " + n + " is: " + z);
// }
// }

// // Circumference of circle
// import java.util.*;
// public class Main{
// public static double circum(double r){
// return 2*3.14*(r);
// }
// public static void main(String[] args){
// Scanner s = new Scanner(System.in);
// System.out.println("Enter the radi:");
// double radi = s.nextDouble();
// double cir = circum(radi);
// System.out.println(cir);
// }
// }

// // Eligible to vote or not
// import java.util.*;
// class Main{
// public static void voteCondition(int x){
// if(x<0){
// System.out.println("Invalid age Entered");
// }
// else if(x<18){
// System.out.println("Person is not eligible to vote");
// }
// else{
// System.out.println("Person is eligible to vote");
// }
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the age of the person:");
// int age = sc.nextInt();
// voteCondition(age);
// }
// }

// // Infinite loop
// class Main{
// public static void main(String[] args){
// int x = 5;
// do{
// System.out.println("Infinite loop");
// x++;
// }while(x>2);
// }
// }

// // Number of pos,neg and zeros entered in specific range
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int pos = 0;
// int neg = 0;
// int zero = 0;
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the numbers:");
// for(int i=0 ; i<10;i++){
// int x = sc.nextInt();
// if(x==0){
// zero++;
// }
// else if(x>0){
// pos++;
// }
// else{
// neg++;
// }
// }
// System.out.println("Number of Zeros entered : "+zero);
// System.out.println("Number of positive numbers entered : "+pos);
// System.out.println("Number of negative numbers entered : "+neg);
// }
// }

// // funtion to find power of a given num
// import java.util.*;
// public class Main{
// public static int power(int x , int p){
// int res = 1;
// for(int i=0;i<p;i++){
// res = res*x;
// }
// return res;
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the number:");
// int num = sc.nextInt();
// System.out.print("Enter the power:");
// int pow = sc.nextInt();
// int z = power(num, pow);
// System.out.println("Result : "+z);
// }
// }

// // Fibbanaci
// import java.util.*;
// public class Main {
//               public static void main(String[] args) {
//                             System.out.print("Enter the number:");
//                             Scanner sc = new Scanner(System.in);
//                             int n = sc.nextInt();
//                             int[] arr = new int[n];
//                             if(n>=1) arr[0] = 0;
//                             if(n>=2) arr[1] = 1;
//                             for(int i=2;i<n;i++){
//                                           arr[i] = arr[i-1] + arr[i-2];
//                             }
//                             sc.close();
//                             System.out.print("Fibbanaci series :");
//                             for(int i=0;i<n;i++){
//                                           System.out.print(arr[i]+" ");
//                             }
//               }
// }

// // Prime checking
// import java.util.*;
// public class Main {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.print("Enter the number :");
//                             int num = sc.nextInt();
//                             boolean isPrime = true;
//                             if(num<=1){
//                                           isPrime = false;
//                             }
//                             for(int i=2;i<num;i++){
//                                           if(num%i==0){
//                                                         isPrime = false;
//                                                         break;
//                                           }
//                             }
//                             if(isPrime){
//                                           System.out.println("Prime");
//                             }
//                             else{
//                                           System.out.println("Not Prime");
//                             }
//                             sc.close();
//               }
// }

// // Type casting
// // Widening Casting (automatically) - converting a smaller type to a larger type size
// // byte -> short -> char -> int -> long -> float -> double
// public class Main {
//               public static void main(String[] args) {
//                             int a = 12;
//                             double b = a;
//                             System.out.println(b);
//               }
// }
// Narrowing Casting (manually) - converting a larger type to a smaller size type
// double -> float -> long -> int -> char -> short -> byte
// public class Main {
//               public static void main(String[] args) {
//                             double a = 13.0;
//                             // int b = a;  // gives error
//                             int b = (int) a;
//                             System.out.println(b);
//               }
// }

// // Java Methods
// import java.util.*;
// public class Main{
// int add(int x,int y){
// int s = x+y;
// return s;
// }
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// System.out.println("enter first num:");
// int a = sc.nextInt();
// System.out.println("Enter the second num:");
// int b = sc.nextInt();
// Main uday = new Main();
// System.out.println("Sum : "+uday.add(a,b));
// }
// }

// // // Java Standard Library Method
// public class Main {
// public static void main(String[] args) {
// System.out.print("Square root of 4 is: " + Math.sqrt(4));
// }
// }






// // // Arrays
// public class Main{
//               public static void main(String[] args) {
//                             int arr[] = {1,2,3};
//                             arr[3] = 5;
//                             System.out.println(arr); //  ArrayIndexOutOfBoundsException occurs
//               }
// }
// import java.util.*;
// public class Main {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.print("Enter the size:");
//                             int n = sc.nextInt();
//                             int arr[] = new int[n];
//                             System.out.println("Enter the elements:");
//                             for(int i=0;i<arr.length;i++){
//                                           arr[i] = sc.nextInt();
//                             }
//                             sc.close();
//                             System.out.println("Entered Elements :");
//                             for(int x:arr){
//                                           System.out.print(x+"\t");
//                             }
//               }
// }

// // // Sum and Average of Array Elements
// import java.util.*;
// public class Main{
// public static void main(String[] args){
//               double sum=0;
//               Scanner sc = new Scanner(System.in);
//               System.out.print("Enter the size of an array:");
//               int n = sc.nextInt();
//               int[] a = new int[n];
//               System.out.println("Enter the elements:");
//               for(int i = 0;i<n;i++){
//                             a[i] = sc.nextInt();
//               }
//               System.out.println("Entered elements:");
//               for(int i = 0;i<n;i++){
//                             System.out.print(a[i]+"\t");
//               }
//               for(int i=0;i<n;i++){
//                             sum+=a[i];
//               }
//               System.out.println("\nSum : "+sum);
//               double avg = (sum)/a.length;
//               System.out.println("Average : "+avg);
// }
// }

// // linear searching in arrays
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n,i,x,u=0;
// System.out.print("Enter the size of an array:");
// n = sc.nextInt();
// int [] a = new int[n];
// System.out.println("Enter the "+n+ " elements:");
// for(i=0;i<n;i++){
// a[i] = sc.nextInt();
// }
// System.out.println("Entered elements:");
// for(i=0;i<n;i++){
// System.out.print(a[i]+"\t");
// }
// System.out.println("\nEnter the number to be searched:");
// x = sc.nextInt();
// for(i=0;i<n;i++){
// if(a[i]==x){
// System.out.println("Number "+x+" is found at index "+i);
// u++;
// }
// else continue;
// }
// if( u == 0){
// System.out.println("not found");
// }
// }
// }

// // copy array
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n,i,x,u=0;
// System.out.print("Enter the size of an array:");
// n = sc.nextInt();
// int [] a = new int[n];
// int [] b = new int[n];
// System.out.println("Enter the "+n+ " elements:");
// for(i=0;i<n;i++){
// a[i] = sc.nextInt();
// }
// System.out.println("Entered elements in A array:");
// for(i=0;i<n;i++){
// System.out.print(a[i]+"\t");
// }
// for(i=0;i<n;i++){
// b[i] = a[i];
// }
// System.out.println("\nCopied elements from array A to B:");
// // for(i=0;i<n;i++){
// // System.out.println(b[i]+"\t");
// // }
// System.out.println(Arrays.toString(b));
// }
// }

// // copy array using System.arraycopy() method
// arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// Scanner sc = new Scanner(System.in);
// int n,i;
// System.out.print("Enter the size of an array:");
// n = sc.nextInt();
// int [] a = new int[n];
// int [] b = new int[a.length];
// int [] c = new int[3];
// System.out.println("Enter the "+n+ " elements:");
// for(i=0;i<n;i++){
// a[i] = sc.nextInt();
// }
// System.out.println("Entered elements in A array:");
// for(i=0;i<n;i++){
// System.out.print(a[i]+"\t");
// }
// System.arraycopy(a,0,b,0,n);
// System.out.println("\nArray B : "+Arrays.toString(b));
// System.arraycopy(a,0,c,0,c.length);
// System.out.println("Array C : "+Arrays.toString(c));
// }
// }

// //  copy array using Array.copyOfRange() method
// The Arrays.copyOfRange() method in Java is used to create a new array by copying a specified range of elements from an existing array. 
// Syntax: Arrays.copyOfRange(originalArray, fromIndex, toIndex);
// originalArray: The array from which the range will be copied.
// fromIndex: The starting index of the range (inclusive).
// toIndex: The ending index of the range (exclusive).
// import java.util.*;
// public class Main{
// public static void main(String[] args){
//               Scanner sc = new Scanner(System.in);
//               int n,i;
//               System.out.print("Enter the size of an array:");
//               n = sc.nextInt();
//               int [] a = new int[n];
//               int [] b = new int[a.length];
//               int [] c = new int[3];
//               System.out.println("Enter the "+n+ " elements:");
//               for(i=0;i<n;i++){
//                             a[i] = sc.nextInt();
//               }
//               System.out.println("Entered elements in A array:");
//               for(i=0;i<n;i++){
//                             System.out.print(a[i]+"\t");
//               }
//               b = Arrays.copyOfRange(a,0,a.length);
//               System.out.println("\nArray B : "+Arrays.toString(b));
//               c = Arrays.copyOfRange(a,1,a.length);
//               System.out.println("Array C : "+Arrays.toString(c));
// }
// }

// // Concatenate Two Arrays using System.arraycopy()
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int n1,n2,l;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the size of first array:");
// n1 = sc.nextInt();
// int[] a = new int[n1];
// System.out.println("Enter the elements:");
// for(int i = 0;i<a.length;i++){
// a[i] = sc.nextInt();
// }
// System.out.print("Enter the size of second array:");
// n2 = sc.nextInt();
// int[] b = new int[n2];
// System.out.println("Enter the elements:");
// for(int i = 0;i<b.length;i++){
// b[i] = sc.nextInt();
// }
// System.out.println("Entered elements:");
// System.out.println("A : "+Arrays.toString(a));
// System.out.println("B : "+Arrays.toString(b));
// l = a.length + b.length;
// int [] res = new int[l];
// System.arraycopy(a, 0, res, 0, a.length);
// System.arraycopy(b, 0, res, a.length,b.length);
// System.out.println("Concatenated array : "+Arrays.toString(res));
// }
// }

// // Concatenate Two Arrays without using System.arraycopy()
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int n1,n2,l;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the size of first array:");
// n1 = sc.nextInt();
// int[] a = new int[n1];
// System.out.println("Enter the elements:");
// for(int i = 0;i<a.length;i++){
// a[i] = sc.nextInt();
// }
// System.out.print("Enter the size of second array:");
// n2 = sc.nextInt();
// int[] b = new int[n2];
// System.out.println("Enter the elements:");
// for(int i = 0;i<b.length;i++){
// b[i] = sc.nextInt();
// }
// System.out.println("Entered elements:");
// System.out.println("A : "+Arrays.toString(a));
// System.out.println("B : "+Arrays.toString(b));
// l = a.length + b.length;
// int [] res = new int[l];
// for(int i=0;i<a.length;i++){
// res[i] = a[i];
// }
// for(int i=0;i<b.length;i++){
// res[a.length+i] = b[i];
// }
// System.out.println("Concatenated array : "+Arrays.toString(res));
// }
// }

// // 2D arrays
// public class Main{
// public static void main(String[] args){
// int [][] a = {{1,2},{3,4},{5,6}};
// System.out.println(a[0][0]);
// System.out.println(a[0][1]);
// System.out.println(a[1][0]);
// }
// }
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int r,c,i,j;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter rows:");
// r = sc.nextInt();
// System.out.print("Enter columns:");
// c = sc.nextInt();
// int [][] a = new int[r][c];
// System.out.println("Enter the elements:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// a[i][j] = sc.nextInt();
// }
// }
// System.out.println("Resultant 2D Array:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(a[i][j]+" ");
// }
// System.out.println();
// }
// }
// }

// // copy 2d array
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int r,c,i,j;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter rows:");
// r = sc.nextInt();
// System.out.print("Enter columns:");
// c = sc.nextInt();
// int [][] a = new int[r][c];
// System.out.println("Enter the elements:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// a[i][j] = sc.nextInt();
// }
// }
// System.out.println("Resultant matrix A:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(a[i][j]+" ");
// }
// System.out.println();
// }
// int [][] b = new int[r][c];
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// b[i][j] = a[i][j];
// }
// }
// System.out.println("Resultant matrix B:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(b[i][j]+" ");
// }
// System.out.println();
// }
// }
// }

// // Copying 2d Arrays using arraycopy()
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int r,c,i,j;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter rows:");
// r = sc.nextInt();
// System.out.print("Enter columns:");
// c = sc.nextInt();
// int [][] a = new int[r][c];
// System.out.println("Enter the elements:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// a[i][j] = sc.nextInt();
// }
// }
// System.out.println("Resultant matrix A:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(a[i][j]+" ");
// }
// System.out.println();
// }
// int [][] b = new int[r][c];
// for(i=0;i<a.length;i++){
// System.arraycopy(a[i], 0, b[i], 0, a[i].length);
// }
// System.out.println("Copied matrix :");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(b[i][j]+" ");
// }
// System.out.println();
// }
// }
// }

// // searching in 2D Arrays
// import java.util.*;
// public class Main{
// public static void main(String[] args){
// int r,c,i,j,x,u=0;
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter rows:");
// r = sc.nextInt();
// System.out.print("Enter columns:");
// c = sc.nextInt();
// int [][] a = new int[r][c];
// System.out.println("Enter the elements:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// a[i][j] = sc.nextInt();
// }
// }
// System.out.println("Resultant 2D Array:");
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// System.out.print(a[i][j]+" ");
// }
// System.out.println();
// }
// System.out.print("Enter the element to be searched : ");
// x = sc.nextInt();
// for(i=0;i<r;i++){
// for(j=0;j<c;j++){
// if(a[i][j] == x){
// System.out.println("Element "+x+" is found at index ( "+i+" , "+j+" )");
// u++;
// }
// else continue;
// }
// }
// if(u==0){
// System.out.println("Not found");
// }
// }
// }








// public class Main {
// public static void main(String[] args) {
// Box box1 = new Box(10, 20, 30);
// Box box2 = new Box(5);
// Box box3 = new Box();
// Box box4 = new Box(box1);
// BoxWeight boxWeight1 = new BoxWeight(15, 25, 35, 50);
// BoxWeight boxWeight2 = new BoxWeight(8, 10);
// System.out.println("Volume of box1: " + box1.volume());
// System.out.println("Volume of box2: " + box2.volume());
// System.out.println("Volume of box3: " + box3.volume());
// System.out.println("Volume of box4: " + box4.volume());
// System.out.println("Volume of boxWeight1: " + boxWeight1.volume());
// System.out.println("Volume of boxWeight2: " + boxWeight2.volume());
// }
// }

// public class Main {
// public static void main(String[]args){
// int A[] = {1,2,3,4,5};
// int B[][] = {{1,2},{3,4}};
// int J[][] = {{1,2},{3,4,5},{6}};
// System.out.println("1-D array :");
// for(int a : A){
// System.out.print(a+" ");
// }
// System.out.println();
// System.out.println("2-D array :");
// for(int row[] : B){
// for(int b :row){
// System.out.print(b+" ");
// }
// System.out.println();
// }
// System.out.println();
// System.out.println("Jagged Array :");
// for(int row[] : J){
// for(int j : row){
// System.out.print(j+" ");
// }
// System.out.println();
// }
// }
// }
