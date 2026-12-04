package java_Jspider.Encapsulation.concept;

import java_Jspider.Encapsulation.concept.BankAccount;

import java.util.Scanner;

public class BankAccountDriver {

    public static void main(String[] args) {


        Scanner sc=new Scanner(System.in);
        BankAccount acc=new BankAccount("Ravi Kumar",1234567890L,"savings",1000,9756373221L);

        while (true){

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

