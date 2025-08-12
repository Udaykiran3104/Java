package Lab;

import java.util.Scanner;


class BankDetails{
              private String accno;
              private String name;
              private String acc_type;
              private long balance;
              Scanner sc = new Scanner(System.in);
              public void openAcc(){
                            System.out.print("Enter the Account number : ");
                            accno = sc.next();
                            System.out.print("Enter the Account holder name : ");
                            name = sc.next();
                            System.out.print("Enter the account type : ");
                            acc_type = sc.next();
                            System.out.print("Enter the Balance : ");
                            balance = sc.nextLong();
              }
              public void Display(){
                            System.out.println("\nAccount Number : " +accno );
                            System.out.println("Acoount Holder Name : " +name );
                            System.out.println("Account Type : " +acc_type );
                            System.out.println("Balance : Rs."+balance+"\n");
              }
              public void Deposit(){
                            System.out.print("Enter the amount to deposit : ");
                            long amt = sc.nextLong();
                            balance = balance + amt;
                            System.out.println("Successfully Deposited\nBalance : RS."+balance);
              }
              public void WithDraw(){
                            System.out.print("Enter the amount to withdraw : ");
                            long amt = sc.nextLong();
                            if(amt<=balance){
                                          balance = balance - amt;
                                          System.out.println("Amount is successfully withdrawn.\nRemaining Balance : RS."+balance);
                            }
                            else{
                                          System.out.println("Insufficient Balance ! \nPlease try again later.");
                            }
              }
              public boolean Search(String ac_no){
                            if(accno.equals(ac_no)){
                                          Display();
                                          return true;
                            }
                            else return false;
              }
}
public class BankingSystem {
              public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            System.out.print("Enter the number of customers do you want to input :");
                            int n = sc.nextInt();
                            BankDetails A[] = new BankDetails[n];
                            for(int i =0;i<A.length;i++){
                                          A[i] = new BankDetails();
                                          System.out.println("Enter Customer - "+(i+1)+" Details :");
                                          A[i].openAcc();
                            }
                            int ch;
                            do{
                                          System.out.println("\n*** Banking System Application ***");
                                          System.out.println("1.Display all accounts\n2.Search by Account number\n3.Deposit\n4.Withdraw\n5.Exit\n");
                                          System.out.print("Enter your option :");
                                          ch = sc.nextInt();
                                          switch(ch){
                                                        case 1 :
                                                        for(int i=0;i<A.length;i++){
                                                                      System.out.println("Customer - "+(i+1));
                                                                      A[i].Display();
                                                        }
                                                        break;

                                                        case 2 :
                                                        System.out.print("Enter Account Number to search : ");
                                                        String ac = sc.next();
                                                        boolean found = false;
                                                        for(int i=0;i<A.length;i++){
                                                                      found = A[i].Search(ac);
                                                                      if(found){
                                                                                    break;
                                                                      }
                                                        }
                                                        if(!found){
                                                                      System.out.println("\n Account not Found !!! \n");
                                                        }
                                                        break;

                                                        case 3 :
                                                        System.out.print("Enter the Account number : ");
                                                        ac = sc.next();
                                                        found = false;
                                                        for(int i=0;i<A.length;i++){
                                                                      found = A[i].Search(ac);
                                                                      if(found){
                                                                                    A[i].Deposit();
                                                                                    break;
                                                                      }
                                                        }
                                                        if(!found){
                                                                      System.out.println("\nAccount does not exist!");
                                                        }
                                                        break;

                                                        case 4 : 
                                                        System.out.print("Enter the Account number :");
                                                        ac = sc.next();
                                                        found = false;
                                                        for(int i=0;i<A.length;i++){
                                                                      found = A[i].Search(ac);
                                                                      if(found){
                                                                                    A[i].WithDraw();
                                                                                    break;
                                                                      }
                                                        }
                                                        if(!found){
                                                                      System.out.println("\nAccount not Found\n");
                                                        }
                                                        break;

                                                        case 5 : System.out.println("See you Soon...");
                                                        break;
                                          }
                            }while(ch!=5);
              }
}
