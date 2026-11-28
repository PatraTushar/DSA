package java_Jspider.constructor;

import java.util.Scanner;

public class EmployeeMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter id ? ");
        int id=sc.nextInt();

        System.out.println(" Enter Name ? ");
        String name=sc.next();

        System.out.println(" Enter Age ? ");
        int age=sc.nextInt();

        System.out.println(" Enter email ? ");
        String email=sc.next();

        System.out.println(" Enter PhoneNumber ? ");
        long number=sc.nextLong();

        System.out.println(" Enter Designation ? ");
        String designation=sc.next();

        System.out.println(" Enter Salary ? ");
        double salary=sc.nextDouble();

        System.out.println(" Enter company Name ? ");
        String company=sc.next();


        System.out.println(" Details :- ");

        Employee e1=new Employee(id,name,age,email,number,designation,salary,company);
        e1.printInfo();



    }
}
