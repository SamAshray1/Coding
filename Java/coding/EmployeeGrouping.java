package coding;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeGrouping {
    public static void main(String[] args){
        Employee emp1 = new Employee(0, "Sam", "IT", 80000.0);
        Employee emp2 = new Employee(1, "John", "HR", 40000.0);
        Employee emp3 = new Employee(2, "Alice", "Finance", 45000.0);
        Employee emp4 = new Employee(3, "Sai", "IT", 100000.0);

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);
        employees.add(emp4);

        List<Employee> groupedEmployees = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment))
        .entrySet().stream()
        .flatMap(entry -> entry.getValue().stream())
        .toList();

        System.out.print("Employee list: ");
        employees.forEach(employee -> System.out.println(" - " + employee.getDepartment()));
        System.out.println("Grouped by department: ");
        groupedEmployees.forEach(employee -> System.out.println(" - " + employee.getDepartment()));

        List<Employee> avgSalaryDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
        .entrySet().stream()
        .map(entry -> new Employee(0, "Average Salary", entry.getKey(), entry.getValue()))
        .toList();

        System.out.println(avgSalaryDepartment.get(0));
        System.out.println("Average salary by department: ");
        avgSalaryDepartment.forEach(employee -> System.out.println(" - " + employee.getDepartment() + ": " + employee.getSalary()));

        String highestPaidPerson = employees.stream()
        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
        .findFirst()
        .map(Employee::getName)
        .orElse("No employee found");

        System.out.println("Highest paid person: " + highestPaidPerson);
        
        Double avgSalary = employees.stream()
        .collect(Collectors.averagingDouble(Employee::getSalary))
        .doubleValue();

        List<Employee> aboveAverageSalary = employees.stream()
        .filter(entry -> entry.getSalary() >= avgSalary)
        .toList();

        System.out.println("Employees with salary above average: ");
        aboveAverageSalary.forEach(employee -> System.out.println(" - " + employee.getName()));
    }
    
}
