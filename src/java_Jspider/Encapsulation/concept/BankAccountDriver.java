package java_Jspider.Encapsulation.concept;

import java_Jspider.Encapsulation.concept.BankAccount;

public class BankAccountDriver {

    public static void main(String[] args) {

        BankAccount acc=new BankAccount("Ravi Kumar",1234567890L,"savings",1000,9756373221L);
        acc.printDetails();



        System.out.println(" updated balance "+acc.getCurrentBalance());

        acc.setMobileNumber(6438427274L);
        System.out.println(" updated mobile number "+acc.getCurrentBalance());
    }
}
