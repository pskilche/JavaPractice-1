package com.kilches.javastreamsadvanced.javatechie;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * If you have Employee class having Id, name,dept.
 * Remove duplicates and sort on basis of dept Using stream api
 */
public class StreamWithEmployee {


    public static void main(String[] args) {

        Employee emp1 = new Employee(1, "Abeer", "Sales");
        Employee emp2 = new Employee(2, "Parag", "Marketing");
        Employee emp3 = new Employee(3, "Sundar", "Engineering");
        Employee emp4 = new Employee(2, "Parag", "Marketing");
        Employee emp5 = new Employee(5, "Sanket", "Research");

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);

        List<Employee> resultList = employeeList.stream()
                .distinct()
                .sorted(Comparator.comparing(Employee::getDepartment))
                .collect(Collectors.toList());

        resultList.forEach(System.out::println);
    }


}

class Employee {
    private int id;
    private String name;
    private String department;

    public Employee() {
    }

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + department;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if(!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return id == e.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
