package programingpractice;

import java.util.*;
import java.util.stream.*;

class Employee {
    private int id;
    private double salary;

    public Employee(int id, double salary) {
        this.id = id;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class AvgSalaryExample {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, 30000),
                new Employee(2, 45000),
                new Employee(3, 50000),
                new Employee(4, 60000)
        );
/////////////avg sal/////
//        double avgSalary = employees.stream()
//                .mapToDouble(e -> e.getSalary())   // using lambda
//                .average()
//                .orElse(0.0);
        
        Double secondHighest = employees.stream()
        		.map(e -> e.getSalary())
        		.distinct()
        		.sorted(Comparator.reverseOrder())
        		.skip(1)
        		.findFirst()
        		.orElse(null);
        		
        System.out.println("Average Salary: " + secondHighest);
    }
}

