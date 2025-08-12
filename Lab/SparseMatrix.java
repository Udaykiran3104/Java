package Lab;

import java.util.Scanner;

public class SparseMatrix {
              public static void main(String[] args) {
                            int m, n;
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter number of rows:");
                            m = sc.nextInt();
                            System.out.println("Enter number of columns:");
                            n = sc.nextInt();
                            int a[][] = new int[m][n];
                            System.out.println("Enter elements of the matrix row by row.");
                            for (int i = 0; i < m; i++) {
                                          for (int j = 0; j < n; j++) {
                                                        a[i][j] = sc.nextInt();
                                          }
                            }
                            System.out.println("Displaying Matrix :");
                            for (int i = 0; i < m; i++) {
                                          for (int j = 0; j < n; j++) {
                                                        System.out.print(a[i][j] + "  ");
                                          }
                                          System.out.println();
                            }
                            int size = m * n;
                            int count = 0;
                            int sum = 0;
                            for (int i = 0; i < m; i++) {
                                          for (int j = 0; j < n; j++) {
                                                        if (a[i][j] == 0) {
                                                                      count++;
                                                        } else {
                                                                      sum = sum + a[i][j];
                                                        }
                                          }
                            }
                            if (count > (size / 2)) {
                                          System.out.println("The given matrix is sparse matrix and the sum is :"
                                                                      + sum);
                            } else {
                                          System.out.println("The given matrix is not a sparse matrix");
                            }
              }

}
