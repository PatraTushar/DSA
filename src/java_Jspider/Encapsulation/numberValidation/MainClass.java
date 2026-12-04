package java_Jspider.Encapsulation.numberValidation;

import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the number ");
        long number = sc.nextLong();



      if (ValidationLayer.validateMobileNumber(number)){

         int otp=ValidationLayer.generateOTP();

          System.out.println(" Your OTP:-"+otp);

          System.out.println(" Enter the otp ");
          int enter=sc.nextInt();

          if (enter==otp){

              System.out.println(" Login successful");
          }

          else {

              System.out.println(" Invalid OTP \n Please try again ");
          }

      }
      else System.out.println(" Invalid Number ");
    }
}
