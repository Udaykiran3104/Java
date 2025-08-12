import java.util.*;

public class AddDist {
              int feet;
              int inches;

              public void Read() {
                            Scanner s = new Scanner(System.in);
                            System.out.println("Enter distance in feet:");
                            feet = s.nextInt();
                            System.out.println("Enter distance in inches:");
                            inches = s.nextInt();
                            s.close();

              }

              public void Display() {
                            System.out.println("Feet : " + feet + "\tInches: " + inches);
              }

              public void Addition(AddDist D1, AddDist D2) {
                            inches = D1.inches + D2.inches;
                            feet = D1.feet + D2.feet + (inches / 12);
                            inches = inches % 12;
              }

              public static void main(String[] args) {
                            while (true) {
                                          System.out.println("Enter the option 0/1 : 0 : for exit and 1 : for continue :");
                                          Scanner sc = new Scanner(System.in);
                                          int val = sc.nextInt();
                                          switch (val) {
                                                        case 1:
                                                                      AddDist D1 = new AddDist();
                                                                      AddDist D2 = new AddDist();
                                                                      AddDist D3 = new AddDist();
                                                                      System.out.println("Enter the first distance:");
                                                                      D1.Read();
                                                                      System.out.println("Enter the second distance:");
                                                                      D2.Read();
                                                                      D3.Addition(D1, D2);
                                                                      System.out.println("Total distance is :");
                                                                      D3.Display();
                                                                      break;
                                                        case 0:
                                                                      System.exit(0);
                                                        default:
                                                                      System.out.println("Enter valid input");
                                                                      break;
                                          }
                                          sc.close();
                            }
              }
}
