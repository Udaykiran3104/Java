import java.util.*;
public class program3 {
              public static void main(Strings[] args){
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the first decimal number :");
                            int decimal1 = sc.nextInt();
                            System.out.println("Enter the second decimal number :");
                            int decimal2 = sc.nextInt();

                            Strings binary1 = decimalToBinary(decimal1);
                            Strings binary2 = decimalToBinary(decimal2);
                            System.out.println("Binary representation of " + decimal1 + ": " + binary1);
                            System.out.println("Binary representation of " + decimal2 + ": " + binary2);
                            
                            Strings sumBinary = addBinary(binary1, binary2);
                            System.out.println("\nSum of binary representations: " + sumBinary);
                            sc.close();
              }
              public static Strings decimalToBinary(int decimal) 
              {
                            if (decimal == 0) 
                            {
                                          return "0";
                            }
                            StringBuilder binary = new StringBuilder();

                            while (decimal > 0) 
                            {
                                          int remainder = decimal % 2;
                                          binary.insert(0, remainder);
                                          decimal /= 2; 
                            }
                            return binary.toString(); 
              }



              public static Strings addBinary(Strings binary1, Strings binary2) 
              {
                            StringBuilder result = new StringBuilder();
                            int carry = 0;
                            int i = binary1.length() - 1;
                            int j = binary2.length() - 1;
                            while (i >= 0 || j >= 0 || carry > 0) 
                            {
                                          int digit1 = i >= 0 ? binary1.charAt(i--) - '0' : 0;
                                          int digit2 = j >= 0 ? binary2.charAt(j--) - '0' : 0;
                                          int sum = digit1 + digit2 + carry;
                                          result.insert(0, sum % 2);
                                          carry = sum / 2;
                            }
                            return result.toString();
              }
}

