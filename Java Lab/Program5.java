import java.util.*;
public class Program5 {
              public static void main(String[] args){
                            int r,c;
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the rows :");
                            r=sc.nextInt();
                            System.out.println("Enter the columns :");
                            c = sc.nextInt();
                            int a[][] = new int[r][c];
                            System.out.println("Enter the elements :");
                            for(int i=0;i<r;i++){
                                          for(int j=0;j<c;j++){
                                                        a[i][j] = sc.nextInt();

                                          }
                            }
                            System.out.print("\nThe entered matrix is : \n");
                            for(int i=0;i<r;i++){
                                          for(int j=0;j<c;j++){
                                                        System.out.print(a[i][j]+"  ");
                                          }
                                          System.out.println();

                            }
                            int size = r*c;
                            int count = 0;
                            int sum = 0;
                            for(int i=0;i<r;i++){
                                          for(int j=0;j<c;j++){
                                                        if (a[i][j] == 0){
                                                                      count++;
                                                        } 
                                                        else{
                                                                      sum = sum + a[i][j];
                                                        }
                                          }
                            }
                            if(count>(size/2)){
                                          System.out.println("It is a Sparse matrix and its sum : "+sum);
                            }
                            else{
                                          System.out.println("It is not a sparse matrix");
                            }
              }
}
