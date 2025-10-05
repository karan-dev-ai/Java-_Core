package classandobject;
class Employee1 {
    int Salary;
    String name;

    public int getSalary() {
        return Salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;

    }
}
    class cellPhone{
        public void ringing(){
            System.out.println("ringing........");
        }
        public void saving(){
            System.out.println("saving........");
        }
        public void eating(){
            System.out.println("eating........");
        }
    }

    class Square {
        int side;

        public int area() {
            return side * side;
        }
    }

    class Tommy{
     public void hitting(){
         System.out.println("hitting........");
     }
     public void eating(){
         System.out.println("eating........");
     }
     public void fitting(){
         System.out.println("fitting........");
     }
    }
public class classandobjprac {
    public static void main(String[] args) {
        Employee1 emp1 = new Employee1();
        emp1.setName("John");
        emp1.Salary = 3000;
        emp1.setName("David");
        emp1.getName();
        System.out.println("Employee Name is "+emp1.getName());
        emp1.getSalary();
        System.out.println("Employee Salary is "+emp1.getSalary());
cellPhone nokia= new cellPhone();
nokia.ringing();
nokia.saving();
nokia.eating();

Square square = new Square();
square.side = 100;
square.area();
        System.out.println(square.area());

        Tommy tommy = new Tommy();
        tommy.fitting();
        tommy.eating();
        tommy.hitting();

    }
}
