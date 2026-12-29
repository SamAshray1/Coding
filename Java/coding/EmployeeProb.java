package coding;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeProb {
    public static void main(String[] args){
        Employee emp1 = new Employee(0, "Sam", "IT", 50000.0);
        Employee emp2 = new Employee(1, "John", "HR", 60000.0);
        Employee emp3 = new Employee(2, "Alice", "Finance", 55000.0);
        Employee emp4 = new Employee(3, "Sai", "IT", 100000.0);

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);
        employees.add(emp4);
        System.out.println("Employee list: " + employees);

        double maxSalary = 0;
        for(int i=0; i<employees.size(); i++){
            Employee emp = employees.get(i);
            if(emp.getSalary() > maxSalary)
                maxSalary = emp.getSalary();
        }
        System.out.println("Max salary is: " + maxSalary);

        // employees.sort(Comparator.comparingDouble(Employee::getSalary));
        // System.out.println("Sorted ascending: " + employees);

        List<Employee> sortedEmployees = employees.stream()
        .sorted(Comparator.comparingDouble(Employee::getSalary))
        .toList();
        System.out.println("Sorted ascending: " + sortedEmployees);

    
}
}
