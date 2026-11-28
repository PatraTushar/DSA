package java_Jspider.constructor;

public class Employee {

    int empID;
    String empName;

    int empAge;

    String email;

    long phoneNumber;
    String designation;

    double salary;

    String company;

    public Employee(int empID, String empName, int empAge, String email, long phoneNumber, String designation, double salary, String company) {

        this.empID = empID;
        this.empName = empName;
        this.empAge = empAge;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.designation = designation;
        this.salary = salary;
        this.company = company;
    }


    public void printInfo() {

        System.out.println(" id : "+this.empID);
        System.out.println(" name : "+this.empName);
        System.out.println(" age : "+this.empAge);
        System.out.println(" email : "+this.email);
        System.out.println(" phoneNumber : "+this.phoneNumber);
        System.out.println(" designation : "+this.designation);
        System.out.println(" salary : "+this.salary);
        System.out.println(" company : "+this.company);
    }


}
