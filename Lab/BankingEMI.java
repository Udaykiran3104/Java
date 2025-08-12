package Lab;
import java.util.Scanner;

abstract class Bank{
              public double CalculateEmi(double principal,int duration,double rateofinterest){
                            double monthlyinterestrate = rateofinterest/1200;
                            double emi = (principal*monthlyinterestrate)/(1-Math.pow(1+monthlyinterestrate,-duration));
                            return emi;
              }
}
class SBI extends Bank{

}
class HDFC extends Bank{

}
class IDFC extends Bank{

}
public class BankingEMI{
              public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the principal amount : ");
                            double principal = sc.nextDouble();
                            System.out.println("\nEnter the number of months for which you want to calculate EMI :");
                            int duration  = sc.nextInt();
                            System.out.println("Enter the rate interest for SBI ( in %) :");
                            double rateofInterestSBI = sc.nextDouble();
                            System.out.println("Enter the rate interest for HDFC ( in %) :");
                            double rateofInterestHDFC = sc.nextDouble();
                            System.out.println("Enter the rate interest for IDFC ( in %) :");
                            double rateofInterestIDFC = sc.nextDouble();
                            var sbi = new SBI();
                            var hdfc = new HDFC();
                            var idfc = new IDFC();
                            double emisbi = sbi.CalculateEmi(principal, duration, rateofInterestSBI);
                            double emihdfc = hdfc.CalculateEmi(principal, duration, rateofInterestHDFC);
                            double emiidfc = idfc.CalculateEmi(principal, duration, rateofInterestIDFC);
                            System.out.println("Monthly EMI (SBI) :"+emisbi);
                            System.out.println("Monthly EMI (HDFC) : "+emihdfc);
                            System.out.println("Monthly EMI (IDFC) : " +emiidfc);
              }
}

