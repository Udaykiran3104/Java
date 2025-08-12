
package Lab;
import java.util.Scanner;
/*When the main method in Java throws an exception, it means that an unhandled exception has occurred in the program, 
and the Java Virtual Machine (JVM) will typically terminate the program. If an exception occurs in the main method and 
it is not caught and handled within the method, the JVM will handle it as an uncaught exception.    */
class Balance extends Exception{
              String message;
              public Balance(String message){
                            this.message = message;
              }
              public String toString(){
                            return message;
              }
}
public class UserdefinedException {
              static double current_balance;
              public static void main(String[] args) throws Balance{
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the amount to deposit :");
                            current_balance = sc.nextDouble();
                            System.out.println("Enter the amount to withdraw:");
                            int n = sc.nextInt();
                            try{
                                          if(n>current_balance){
                                                        throw new Balance("Insufficient balance!");
                                          }
                                          else{
                                                        System.out.println("Transaction Successful! Your Current Balance is : " + (current_balance - n));
                                          }
                            }
                            catch(Balance e){
                                          e.printStackTrace();
                            }      
              }
}
