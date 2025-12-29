package sample;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class StreamsTest {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(1, "Rohit", "Mall", 30, "Male", "Mechanical Engineering", 2015, "Mumbai", 122),
                new Student(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi", 67),
                new Student(3, "Ankit", "Patil", 25, "Female", "Mechanical Engineering", 2019, "Kerala", 164),
                new Student(4, "Satish Ray", "Malaghan", 30, "Male", "Mechanical Engineering", 2014, "Kerala", 26),
                new Student(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai", 12),
                new Student(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka", 90),
                new Student(7, "Arun", "Vittal", 26, "Male", "Electronics Engineering", 2014, "Karnataka", 324),
                new Student(8, "Nam", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka", 433),
                new Student(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Karnataka", 7),
                new Student(10, "Shubham", "Pandey", 26, "Male", "Instrumentation Engineering", 2017, "Mumbai", 98));

        //list of students whose name starts with A
//        List<Student> startsWithA = list.stream().filter(s -> s.getFirstName().startsWith("A")).collect(Collectors.toList());
//        System.out.println(startsWithA);

        //max age of student
//        OptionalInt age = list.stream().mapToInt(Student::getAge).max();
//        System.out.println(age.getAsInt());

        //unique departments
//        List<String> departments = list.stream().map(Student::getDepartmantName)
//                .distinct().collect(Collectors.toList());;
//        System.out.println(departments);

        //count of students department wise
//        Map<String, Long> countsMap = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting()));
//        System.out.println(countsMap);

        List<Student> ageLessThanThirty = list.stream().filter(s -> s.getAge() < 30).collect(Collectors.toList());;

        List<Student> result = list.stream().filter(s-> s.getFirstName().contains("S") && s.getAge()>26).collect(Collectors.toList());

        System.out.println(result);

    }
}
