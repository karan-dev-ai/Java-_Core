package classandobject;
class Employee{
    int Salary;
    String Name;
    int id;
    String name;
    public void printDetails(){
        System.out.println("Employee details:");
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
    }

    public int getSalary() {
        return Salary;
    }
}
public class classandobject {
    public static void main(String[] args) {
        System.out.println("This is a custom class.");
        Employee emp = new Employee();//Instantiating a new Employee object
        Employee emp2 = new Employee();
        //Setting properties
        emp.id = 100;
        emp.name = "Zhandu";
        emp.Salary = 2000;
        emp2.id = 200;
        emp2.name = "John the Don";
        emp2.Salary = 3000;

        //Printing the attributes
//        System.out.println(emp.id);
//        System.out.println(emp.name);
         emp.printDetails();
         emp2.printDetails();
        System.out.println(emp.getSalary());


    }
}
