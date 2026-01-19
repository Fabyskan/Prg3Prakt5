package org.example;

import java.util.Arrays;
import java.util.Collection;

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
        
    }
}
