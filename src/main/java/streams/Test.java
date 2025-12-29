package streams;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Test {
    public static void main(String[] args) {

        //array stream
//        OptionalDouble average = Arrays.stream(new int[]{2,4,6,8,10})
//                .map(x -> x*x)
//                .average();
//        average.ifPresent(System.out::println);

        //list stream
        List<String> people = Arrays.asList("Vijay", "Shivam", "Yuvraj", "Sawan");
        people.stream()
                .map(String::toLowerCase)
                .filter(x -> x.startsWith("s"))
                .forEach(System.out::println);
    }
}
