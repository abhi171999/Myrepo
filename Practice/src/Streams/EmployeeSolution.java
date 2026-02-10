package Streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeSolution {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "HR", 45000),
                new Employee(3, "Charlie", "IT", 75000),
                new Employee(4, "David", "Finance", 90000),
                new Employee(5, "Eve", "HR", 55000),
                new Employee(6, "Frank", "Finance", 40000),
                new Employee(7, "Grace", "IT", 50000)
        );

        List<String> greaterSalary = q10(employees);
        System.out.println(greaterSalary);
        Map<String, List<Employee>> map = q12(employees);
        System.out.println(map);
    }

    public static List<String> q10(List<Employee> list){
        return list.stream()
                .filter(n -> n.getSalary() > 50000)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    public static double q11(List<Employee> list){
        return list.stream()
                .collect(Collectors.maxBy(Comparator.comparing(Employee::getSalary)))
                .map(Employee::getSalary)
                .orElseThrow(() -> new IllegalArgumentException("No highest salary"));
    }

    public static Map<String, List<Employee>> q12(List<Employee> list){
        return list.stream()
                .collect(Collectors.groupingBy(Employee::getDept));
    }
}
