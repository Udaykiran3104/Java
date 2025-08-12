package Lab;

import java.util.Scanner;

public class BinarySum {
              public static String DecimalToBinary(int n) {
                            if (n == 0) {
                                          return "0";
                            }
                            StringBuilder res = new StringBuilder();
                            while (n > 0) {
                                          int rem = n % 2;
                                          res.insert(0, rem);
                                          n = n / 2;
                            }
                            return res.toString();
              }

              public static String AddBinary(String s1, String s2) {
                            int carry = 0;
                            int i = s1.length() - 1;
                            int j = s2.length() - 1;
                            StringBuilder res = new StringBuilder();
                            while (i >= 0 || j >= 0 || carry > 0) {
                                          int digit1 = i >= 0 ? s1.charAt(i--) - '0' : 0;
                                          int digit2 = j >= 0 ? s2.charAt(j--) - '0' : 0;
                                          int sum = digit1 + digit2 + carry;
                                          res.insert(0, sum % 2);
                                          carry = sum / 2;
                            }
                            return res.toString();
              }

              public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the first decimal num:");
                            int d1 = sc.nextInt();
                            System.out.println("Enter the second decimal num:");
                            int d2 = sc.nextInt();
                            String b1 = DecimalToBinary(d1);
                            String b2 = DecimalToBinary(d2);
                            System.out.println("The binary representation of " + d1 + " is :" + b1);
                            System.out.println("The binary representation of " + d2 + " is :" + b2);
                            String sum = AddBinary(b1, b2);
                            System.out.println("The Sum of " + d1 + " and " + d2 + " in binary is :" + sum);
              }
}
