package sample;

import java.util.*;
import java.util.stream.Collectors;

public class Interview {

    public static void main(String[] args) {
//        List<String> listWithDuplicates = new ArrayList<>();
//        listWithDuplicates.add("apple");
//        listWithDuplicates.add("orange");
//        listWithDuplicates.add("banana");
//        listWithDuplicates.add("apple");
//        listWithDuplicates.add("orange");
//
//        // Print the original list
//        System.out.println("Original list: " + listWithDuplicates);
//
//        List<String> result = listWithDuplicates.stream().distinct().collect(Collectors.toList());
//        System.out.println("List without duplicates:" + result);


        class Employee {
            String name;
            int age;
            double salary;

            Employee(String name, int age, double salary) {
                this.name = name;
                this.age = age;
                this.salary = salary;
            }

            public int getAge() {
                return age;
            }

            public double getSalary() {
                return salary;
            }

            @Override
            public String toString() {
                return "Employee{name='" + name + "', age=" + age + ", salary=" + salary + '}';
            }
        }

        // List of employees
        List<Employee> employees = Arrays.asList(
                new Employee("John", 30, 60000),
                new Employee("Jane", 22, 50000),
                new Employee("Jack", 26, 70000),
                new Employee("Jill", 24, 40000),
                new Employee("Joe", 28, 65000)
        );

//        OptionalDouble averageSalary = employees.stream().filter(e -> e.getAge() > 25)
//                .mapToDouble(Employee::getSalary)
//                .average();
//        if(averageSalary.isPresent()) {
//            System.out.println(averageSalary.getAsDouble());
//        }

        List<Employee> sortedList = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.toList());

        System.out.println(sortedList);



    }
}
