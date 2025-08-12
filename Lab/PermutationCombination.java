package Lab;
// When a variable or method is declared as static, it means it belongs to the class rather than an instance of the class.

import java.util.Scanner;

public class PermutationCombination {
              static int fact(int n) {
                            if (n == 0 || n == 1)
                                          return 1;
                            else
                                          return n * fact(n - 1);
              }

              static int npr(int n, int r) {
                            if (r == 0)
                                          return 1;
                            else
                                          return (fact(n) / (fact(n - r)));
              }

              static int ncr(int n, int r) {
                            if (r == 0 || r == n)
                                          return 1;
                            else
                                          return (fact(n) / (fact(n - r) * fact(r)));
              }

              public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the option ( 0 for npr and 1 for ncr)");
                            int ch = sc.nextInt();
                            System.out.println("Enter n : ");
                            int n = sc.nextInt();
                            System.out.println("Enter r : ");
                            int r = sc.nextInt();
                            switch (ch) {
                                          case 0:
                                                        if (n >= r) {
                                                                      System.out.println("nPr = " + npr(n, r));
                                                        } else {
                                                                      System.out.println("Invalid input");
                                                        }
                                                        break;
                                          case 1:
                                                        if (n >= r) {
                                                                      System.out.println("nCr = " + ncr(n, r));
                                                        } else {
                                                                      System.out.println("Invalid input");
                                                        }
                                                        break;
                                          default:
                                                        System.out.println("Invalid input! try again");
                            }
              }
}
