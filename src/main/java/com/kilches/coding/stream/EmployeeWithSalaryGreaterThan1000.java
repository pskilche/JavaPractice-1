package main.java.com.kilches.coding.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Using Stream API filter all emp list where salary is greater than 10000
 */
public class EmployeeWithSalaryGreaterThan1000 {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Parag", 12000),
                new Employee(2, "Neha", 9000),
                new Employee(3, "Amit", 15000),
                new Employee(4, "Ravi", 8000),
                new Employee(5, "Sneha", 20000)
        );

        employees.stream().filter(employee -> employee.getSalary() > 1000).collect(Collectors.toList());

    }


}
