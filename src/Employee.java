import java.io.StringReader;

public class Employee {

    int id;
    String name;
    char gender;
    String company;
    double salary;

    Employee(int id, String name, char gender, String company, double salary) {

        this.id = id;
        this.name = name;
        this.gender = gender;
        this.company = company;
        this.salary = salary;


    }


    public String toString() {

        return " id : " + id + " name : " + name + " gender : " + gender + " company : " + company + " salary " + salary;
    }

    public static void main(String[] args) {

        Employee e1=new Employee(101,"Rahul",'M',"Google",100000.00);
        System.out.println(e1);
        Employee e2=new Employee(201,"Shweta",'F',"Deloitte",80000.00);
        System.out.println(e2);


    }
}
