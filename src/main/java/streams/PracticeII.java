package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeII {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("VIJAY","TEJAS","RAVI","VINAY");
        List<String> lowerCase = list.stream().map(String::toLowerCase).collect(Collectors.toList());
//        System.out.println(lowerCase);

        List<Integer> numbers = Arrays.asList(1,2,2,3,4,4,5,6,7,8,9);
        int sumOfEven = numbers.stream().filter(n -> n%2==0).reduce(Integer::sum).get();
//        System.out.println(sumOfEven);

        List<Integer> unique = numbers.stream().distinct().collect(Collectors.toList());
//        System.out.println(unique);

        long count = list.stream().filter(s->s.startsWith("VI")).count();
//        System.out.println(count);

        List<String> sortedList = list.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
//        System.out.println(sortedList);

        int max = numbers.stream().max(Integer::compare).get();
//        System.out.println(max);

        int secondHighest = numbers.stream().sorted(Collections.reverseOrder()).skip(1).findFirst().get();
//        System.out.println(secondHighest);

        Map<Integer, List<String>> result = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(result);

    }
}
