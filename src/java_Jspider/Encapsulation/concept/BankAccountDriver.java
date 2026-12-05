package java_Jspider.Encapsulation.concept;

import java.util.Scanner;

public class BankAccountDriver {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println(" Enter To Indian Banking ");
        System.out.println(" welcome to the LOGIN APPLICATION ");
        System.out.print(" Enter Your Mobile Number : ");
        long number=sc.nextLong();

        if (ValidationLayer.validateMobileNumber(number)){

            int otp=ValidationLayer.generateOTP();
            System.out.println(" The OTP is "+otp);

            System.out.print(" Enter OTP : ");
            int displayedOTP=sc.nextInt();


            if (otp==displayedOTP){

                System.out.print(" Enter the accountHolderName : ");
                String name = sc.next();

                System.out.print(" Enter Account Number : ");
                long accNumber = sc.nextLong();

                System.out.print(" Enter Account Type : ");
                int type=sc.nextInt();
                String accType = ValidationLayer.accountType(type);
                System.out.println(" Account Type is : "+accType);

                System.out.print(" Enter current Balance : ");
                double balance = sc.nextDouble();

                System.out.print(" Enter Mobile Number : ");
                long mobileNumber = sc.nextLong();

                BankAccount acc = new BankAccount(name, accNumber, accType, balance, mobileNumber);

                System.out.println(" Account Registered Successfully : ");
                System.out.println(" Welcome @ "+name);



                while (true) {

                    System.out.println("\n===== ICICI BANK =====");
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Check Balance");
                    System.out.println("4. Account Details");
                    System.out.println("5. Logout");

                    System.out.print("Enter your choice: ");
                    int choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            System.out.print("Enter deposit amount: ");
                            double depositAmount = sc.nextDouble();

                            acc.deposit(depositAmount);
                            break;

                        case 2:
                            System.out.print("Enter withdrawal amount: ");
                            double withdrawAmount = sc.nextDouble();

                            acc.withdraw(withdrawAmount);
                            break;

                        case 3:
                            acc.checkBalance();
                            break;

                        case 4:
                            acc.printDetails();
                            break;

                        case 5:
                            System.out.println("Thank you for using ICICI Bank");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid choice");
                    }
                }







            }





        }













    }

}

