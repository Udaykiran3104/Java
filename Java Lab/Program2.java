import java.util.*;
public class Program2{
              public static int fact(int n){
                            if( n == 0 || n == 1){
                                          return 1;
                            }
                            else{
                                          return n*fact(n-1);
                            }
              }
              public static int npr(int n,int r){
                            if ( r == 0 ){
                                          return 1;
                            }
                            else{
                                          return (fact(n)/fact(n-r));
                            }
              }
              public static int ncr(int n,int r){
                            if(r==0){
                                          return 1;
                            }
                            else{
                                          return fact(n)/(fact(n-r)*fact(r));
                            }
              }
              public static void main(String[] args){
                            int choice,n,r;
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the choice : 0 for npr or 1 for ncr");
                            choice = sc.nextInt();
                            System.out.print("Enter n : ");
                            n = sc.nextInt();
                            System.out.print("Enter r : ");
                            r = sc.nextInt();
                            switch(choice){
                                          case 0 :
                                          if(n>=r){
                                                        System.out.println("npr : "+npr(n,r));
                                          }
                                          else{
                                                        System.out.println("Please enter valid input ( n>=r>=0 )");
                                          }
                                          break;
                                          case 1 :
                                          if(n>=r){
                                                        System.out.println("ncr : "+ncr(n,r));
                                          }
                                          else{
                                                        System.out.println("Please enter valid input ( n>=r>=0 )");
                                          }
                                          break;
                            }
              }             
}