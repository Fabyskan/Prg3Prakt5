package example;
import org.example.Koans;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.LongStream;

import static org.junit.jupiter.api.Assertions.*;
public class KoansTest {

        // =============================
        // Tests für distinctEntries
        // =============================

        @Test
        void distinctEntries_withDuplicates() {
            Collection<String> data = List.of("a", "b", "a", "c", "b");

            long result = Koans.distinctEntries(data);

            assertEquals(3, result);
        }

        @Test
        void distinctEntries_allDistinct() {
            Collection<Integer> data = List.of(1, 2, 3, 4);

            long result = Koans.distinctEntries(data);

            assertEquals(4, result);
        }

        @Test
        void distinctEntries_emptyCollection() {
            Collection<String> data = List.of();

            long result = Koans.distinctEntries(data);

            assertEquals(0, result);
        }

        // =============================
        // Tests für countEvenNumbers
        // =============================

        @Test
        void countEvenNumbers_mixedNumbers() {
            int[] numbers = {1, 2, 3, 4, 6, 7};

            long result = Koans.countEvenNumbers(numbers);

            assertEquals(3, result);
        }

        @Test
        void countEvenNumbers_noEvenNumbers() {
            int[] numbers = {1, 3, 5, 7};

            long result = Koans.countEvenNumbers(numbers);

            assertEquals(0, result);
        }

        @Test
        void countEvenNumbers_emptyArray() {
            int[] numbers = {};

            long result = Koans.countEvenNumbers(numbers);

            assertEquals(0, result);
        }

        // =============================
        // Tests für intsFromStrings
        // =============================

        @Test
        void intsFromStrings_validNumbers() {
            String[] input = {"1", "2", "42", "-7"};

            int[] result = Koans.intsFromStrings(input);

            assertArrayEquals(new int[]{1, 2, 42, -7}, result);
        }

        @Test
        void intsFromStrings_emptyArray() {
            String[] input = {};

            int[] result = Koans.intsFromStrings(input);

            assertArrayEquals(new int[]{}, result);
        }

        @Test
        void intsFromStrings_invalidNumber_throwsException() {
            String[] input = {"1", "abc", "3"};

            assertThrows(NumberFormatException.class, () ->
                    Koans.intsFromStrings(input)
            );
        }

        // =============================
        // Tests für randomSum
        // =============================

        @Test
        void randomSum_correctLength() {
            int n = 10;

            double[] result = Koans.randomSum(n);

            assertEquals(n, result.length);
        }

        @Test
        void randomSum_valuesInRange() {
            int n = 100;

            double[] result = Koans.randomSum(n);

            for (double value : result) {
                assertTrue(value >= 0.0 && value < 1.0);
            }
        }

        @Test
        void randomSum_zeroLength() {
            double[] result = Koans.randomSum(0);

            assertEquals(0, result.length);
        }

    // =============================
    // Tests für dotProduct
    // =============================

    @Test
    void dotProduct_standardVectors() {
        double[] v1 = {1.0, 3.0, -5.0};
        double[] v2 = {4.0, -2.0, -1.0};

        double result = Koans.dotProduct(v1, v2);

        // 0.001 ist die Toleranz (delta) für double-Vergleiche
        assertEquals(3.0, result, 0.001);
    }

    @Test
    void dotProduct_withZeros() {
        double[] v1 = {1.0, 0.0, 5.0};
        double[] v2 = {0.0, 9.0, 0.0};

        double result = Koans.dotProduct(v1, v2);

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void dotProduct_emptyArrays() {
        double[] v1 = {};
        double[] v2 = {};

        double result = Koans.dotProduct(v1, v2);

        assertEquals(0.0, result, 0.001);
    }

    // =============================
    // Tests für stringsForLength
    // =============================

    @Test
    void stringsForLength_groupsByLength() {
        Collection<String> input = List.of("a", "bb", "ccc", "dd");

        java.util.Map<Integer, List<String>> result = Koans.stringsForLength(input);

        assertEquals(3, result.size()); // Längen 1, 2 und 3
        assertEquals(List.of("a"), result.get(1));
        assertEquals(List.of("bb", "dd"), result.get(2));
        assertEquals(List.of("ccc"), result.get(3));
    }

    @Test
    void stringsForLength_removesDuplicates() {
        Collection<String> input = List.of("test", "test", "java");

        java.util.Map<Integer, List<String>> result = Koans.stringsForLength(input);

        // "test" sollte trotz doppelter Eingabe nur einmal in der Liste für Länge 4 sein
        assertEquals(2, result.get(4).size());
        assertTrue(result.get(4).contains("test"));
        assertTrue(result.get(4).contains("java"));
    }

    @Test
    void stringsForLength_emptyCollection() {
        Collection<String> input = List.of();

        java.util.Map<Integer, List<String>> result = Koans.stringsForLength(input);

        assertTrue(result.isEmpty());
    }

}
