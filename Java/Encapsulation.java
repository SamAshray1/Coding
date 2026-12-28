class Employee{
    // private keyword keeps the variables hidden from outside the class.. can only be accessed through methods of the class
    // To control access to internal data, enforce validation, and protect object state.
    private String name;
    private double salary;

    public String setSalary(double salary){
        this.salary = salary;
        return "Salary set to: " + salary;
    }

    public double getSalary(){
        return salary;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Employee emp = new Employee();
        System.out.println(emp.setSalary(50000));
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}