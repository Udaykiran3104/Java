
// Find Odd or Even number
// import java.util.Scanner;
// public class Interview {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter the num :");
//                             int x = sc.nextInt();
//                             if(x%2==0){
//                                           System.out.println("Even");
//                             }
//                             else{
//                                           System.out.println("Odd");
//                             }
//                             sc.close();
//               }
// }

// Find Prime Number
// import java.lang.Math;
// import java.util.*;
// public class Interview {
//               public static void main(String[] args) {
//                      Scanner sc = new Scanner(System.in);
//                      System.out.println("Enter the num :");  
//                      int n = sc.nextInt();
//                      System.out.println("Num is Prime? :"+isPrime(n));
//                      sc.close();     
//               }
//               public static Boolean isPrime(int n){
//                             for(int i=2;i<=Math.sqrt(n);i++){
//                                           if(n%i==0){
//                                                         return false;    
//                                           }
//                             }
//                             return true;
//               }
// }
// Loop	                            Checks Up To	              Efficient?
// i = 2; i <= num / 2; i++	              Half the number	Moderate
// i = 2; i < n; i++	              One less than n	Less efficient
// i = 2; i * i <= num; i++	              Square root of num	Most efficient ✅

// Fibonacci series 
// import java.util.*;
// public class Interview {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter the number of terms :");
//                             int n= sc.nextInt();
//                             int arr[] = new int[n];
//                             if(n>=1) arr[0] = 0;
//                             if(n>=2) arr[1] = 1;
//                             for(int i=2;i<n;i++){
//                                           arr[i] = arr[i-1] + arr[i-2];
//                             }
//                             System.out.println("Fibanacci series :");
//                             for(int x:arr){
//                                           System.out.print(x+" ");
//                             }
//                             sc.close();                           
//               }
// }
// public class Interview{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.println("Enter number of terms:");
//         int number = sc.nextInt();  
//         int first = 0, second = 1, next;
//         System.out.println("Fibonacci series is:");
//         for (int i = 0; i < number; i++) {  
//             System.out.print(first + " "); 
//             next = first + second;
//             first = second;
//             second = next;
//         }
//         sc.close();
//     }
// }

// swap two numbers without using third variable
// public class Interview {
//               public static void main(String[] args) {
//                             int a=5;
//                             int b=10;
//                             System.out.println("Before Swapping");
//                             System.out.print("a = "+a+", b = "+b);
//                             a = a+b;
//                             b = a-b;
//                             a = a-b;
//                             System.out.println("\nAfter Swapping");
//                             System.out.print("a = "+a+", b = "+b);
//               }
// }

// Find Factorial on given Number
// import java.util.*;
// public class Interview {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter the number:");
//                             int n = sc.nextInt();
//                             if (n < 0) {
//                                           System.out.println("Can't find the factorial of negative integers");
//                             } else {
//                                           int res = fact(n);
//                                           System.out.println("Factorial of " + n + " : " + res);
//                             }
//                             sc.close();
//               }
//               public static int fact(int n) {
//                             if (n == 0 || n == 1) {
//                                           return 1;
//                             } else {
//                                           return n * fact(n - 1);
//                             }
//               }
// }
// import java.util.*;
// public class Interview {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the number:");
//         int n = sc.nextInt();
//         if (n < 0) {
//             System.out.println("Can't find the factorial of negative integers");
//         } else {
//             int res = 1;
//             for (int i = 1; i <= n; i++) {
//                 res = res * i;
//             }
//             System.out.println("Factorial of " + n + " : " + res);
//         }
//         sc.close();
//     }
// }

// Reverse Number
// import java.util.*;
// public class Interview {
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the num");
//     int n = sc.nextInt();
//     int remainder,rev=0;
//     while (n>0){
//       remainder=n%10;
//       rev = rev*10+remainder;
//       n = n/10;
//     }
//     System.out.println("Reversed number : "+rev);
//     sc.close();
//   }  
// }

// Check for Armstrong Number
// An Armstrong Number is a number that is equal to the sum of its own digits each raised to the power of the number of digits.
// Number : 153
// Digits: 1, 5, 3
// Number of digits: 3
// Calculation: (1)^3 + (5)^3 + (3)^3 = 153
// ✅ So 153 is an Armstrong number.
// 
// import java.util.Scanner;
// public class Interview {
//               public static void main(String[] args) {
//                             Scanner sc = new Scanner(System.in);
//                             System.out.println("Enter the num to check for Armstrong :");
//                             int num = sc.nextInt();
//                             if(isArmStrong(num)){
//                                           System.out.println("It is an Armstrong number");
//                             }
//                             else{
//                                           System.out.println("It is not a Armstrong number");
//                             }
//                             sc.close();
//               }
//               public static Boolean isArmStrong(int num){
//                             int original = num;
//                             int sum = 0;
//                             int n = String.valueOf(num).length();
//                             while (num>0) {
//                                           int digit = num%10;
//                                           sum+=Math.pow(digit, n);
//                                           num/=10;
//                             }
//                             if(sum==original) return true;
//                             else return false;
//               }
// }

// Printing first 20 Armstrong Number
// public class Interview {
//               public static void main(String[] args) {
//                             System.out.println("Printing first 10 Armstrong Numbers");
//                             int count = 0;
//                             int num = 0;
//                             while(count<20){
//                                           if(isArmStrong(num)){
//                                                         System.out.print(num+" ");
//                                                         count++;
//                                           }
//                                           num++;
//                             }
//               }
//               public static Boolean isArmStrong(int num){
//                             int original = num;
//                             int sum = 0;
//                             int n = String.valueOf(num).length();
//                             while (num>0) {
//                                           int digit = num%10;
//                                           sum+=Math.pow(digit, n);
//                                           num/=10;
//                             }
//                             return sum==original;
//               }
// }

























