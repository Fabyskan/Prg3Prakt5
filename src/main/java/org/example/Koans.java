package org.example;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Koans {

    public static <T> long distinctEntries(Collection<T> entries) {
        return entries.stream()
                .distinct()
                .count();
    }

    public static long countEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(x -> x % 2 == 0)
                .count();
    }

    public static int[] intsFromStrings(String[] strings){
        return Arrays.stream(strings)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    public static double[] randomSum(int n){
        return  IntStream.range(0,n)
                .mapToDouble( x -> Math.random())
                .toArray();
    }

    public static double dotProduct(double[] v1, double[] v2){
        return IntStream.range(0, v1.length)
                .mapToDouble(i -> v1[i]*v2[i])
                .sum();
    }

    public static Map<Integer, List<String>>stringsForLength(Collection<String> strings){
        return strings.stream()
                .distinct()
                .collect(Collectors.groupingBy(String::length));
    }

    public static LongStream collatzSeries(long start) {
        return LongStream.concat(
                LongStream.iterate(start, n -> n > 1, n -> n % 2 == 0 ? n / 2 : 3 * n + 1),
                LongStream.of(1)
        );
    }

//    public static LongStream collatzTruncated(int start)
//
//
//    public static boolean collatzOrbit(int start)
//
//
//    public static boolean collatzTrueForLimit(int limit)

//


}
