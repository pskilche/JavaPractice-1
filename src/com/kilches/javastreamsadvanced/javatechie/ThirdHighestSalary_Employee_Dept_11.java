package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.List;

/**
 * Given two classes
 * public class Employee {
 *  private int empid;
 *  private String name;
 *  private double salary;
 *  private int deptId;
 * }
 *
 * public class Department {
 *  private int deptid;
 *  private String deptname;
 * }
 *
 * Find the department name with the 3rd highest sum of salaries
 */

public class ThirdHighestSalary_Employee_Dept_11 {
    public static void main(String[] args) {

        List<Employee1> employees = Arrays.asList(
                new Employee1(1, "A", 5000, 10),
                new Employee1(2, "B", 6000, 20),
                new Employee1(3, "C", 7000, 10),
                new Employee1(4, "D", 8000, 30),
                new Employee1(5, "E", 2000, 20),
                new Employee1(6, "F", 9000, 30),
                new Employee1(7, "G", 1000, 40)
        );

        List<Department1> departments = Arrays.asList(
                new Department1(10, "HR"),
                new Department1(20, "Finance"),
                new Department1(30, "Engineering"),
                new Department1(40, "Sales")
        );




    }
}

class Employee1 {

    private int empid;
    private String name;
    private double salary;
    private int deptId;


    public Employee1() {

    }


    public Employee1(int empid, String name, double salary, int deptId) {
        this.empid = empid;
        this.name = name;
        this.salary = salary;
        this.deptId = deptId;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
}

class Department1 {

    private int deptid;
    private String deptName;

    public Department1() {

    }

    public Department1(int deptid, String deptName) {
        this.deptid = deptid;
        this.deptName = deptName;
    }

    public int getDeptid() {
        return deptid;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
}

