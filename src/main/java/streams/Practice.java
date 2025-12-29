package streams;

import java.util.*;
import java.util.stream.Collectors;

public class Practice {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,1,2,3,4,4,5,6,7,7,8,9,9);

        //sum of integers
        Optional<Integer> result = list.stream().reduce(Integer::sum);
        System.out.println(result.get());

        //average of integers
        OptionalDouble average = list.stream().mapToInt(e -> e).average();
        System.out.println(average.isPresent()?average.getAsDouble():0d);

//        double filteredAverage = list.stream().map(e -> e*e)
//                        .filter(e -> e>100)
//                        .mapToInt(e->e).average().getAsDouble();
//        System.out.println(filteredAverage);

        //duplicates
        Set<Integer> duplicates = list.stream().filter(e -> Collections.frequency(list, e)>1).collect(Collectors.toSet());
        System.out.println(duplicates);

        //min max
        int max = list.stream().max(Comparator.comparing(Integer::valueOf)).get();
        System.out.println(max);

        //sort
        List<Integer> ascending = list.stream().sorted().collect(Collectors.toList());
        List<Integer> descending = list.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
        System.out.println(ascending);
        System.out.println(descending);

        int secondMax = descending.stream().distinct().limit(2).skip(1).findFirst().get();
        int secondMin = ascending.stream().distinct().limit(2).skip(1).findFirst().get();
        System.out.println(secondMax);
        System.out.println(secondMin);
    }
}
