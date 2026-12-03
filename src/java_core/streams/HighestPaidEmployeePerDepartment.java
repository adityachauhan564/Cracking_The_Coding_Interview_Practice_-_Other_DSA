package java_core.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Interview Prep (Airtel Payment Bank) — Highest Paid Employee Per Department.
 * <p>
 * Given a list of employees with department, name, and salary, find the highest-paid
 * employee in each department using the Java 8 Stream API.
 */
public class HighestPaidEmployeePerDepartment {

    public record Employee(String dept, String name, int salary) {}

    /**
     * Approach 1: Collectors.groupingBy + Collectors.collectingAndThen(Collectors.maxBy(...)).
     * <p>
     * Time Complexity: O(N) where N is the number of employees.
     * Space Complexity: O(D) where D is the number of distinct departments.
     */
    public static Map<String, String> findHighestPaidGroupingBy(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(Employee::salary)),
                                opt -> opt.map(e -> e.name() + "(" + e.salary() + ")")
                                        .orElse("N/A")
                        )
                ));
    }

    /**
     * Approach 2: Collectors.toMap with BinaryOperator.maxBy merge function.
     * <p>
     * Time Complexity: O(N).
     * Space Complexity: O(D).
     */
    public static Map<String, Employee> findHighestPaidToMap(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.toMap(
                        Employee::dept,
                        Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparingInt(Employee::salary))
                ));
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Eng", "Asha", 90000),
                new Employee("Eng", "Bob", 75000),
                new Employee("Eng", "Charlie", 60000),
                new Employee("Sales", "Diana", 55000),
                new Employee("Sales", "Eve", 45000),
                new Employee("HR", "Fosos", 30000)
        );

        System.out.println("Approach 1 (groupingBy): " + findHighestPaidGroupingBy(employees));
        System.out.println("Approach 2 (toMap):      " + findHighestPaidToMap(employees));
    }
}
