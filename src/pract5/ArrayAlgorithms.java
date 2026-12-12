package pract5;

import java.util.ArrayList;
import java.util.Objects;

public class ArrayAlgorithms {
    public static <E> ArrayList<E> removeDuplicates(ArrayList<E> values) {
        ArrayList<E> unique = new ArrayList<>();
        for (E value : values) {
            if (!unique.contains(value)) {
                unique.add(value);
            }
        }
        return unique;
    }

    public static <E> int linearSearch(E[] values, E target) {
        for (int index = 0; index < values.length; index++) {
            if (Objects.equals(values[index], target)) {
                return index;
            }
        }
        return -1;
    }

    public static <E extends Comparable<? super E>> E max(E[] values) {
        E largest = null;
        for (E value : values) {
            largest = larger(largest, value);
        }
        return requireMaximum(largest);
    }

    public static <E extends Comparable<? super E>> E max(E[][] values) {
        E largest = null;
        for (E[] row : values) {
            for (E value : row) {
                largest = larger(largest, value);
            }
        }
        return requireMaximum(largest);
    }

    private static <E extends Comparable<? super E>> E larger(E largest, E value) {
        Objects.requireNonNull(value, "Массив должен содержать сравнимые значения");
        return largest == null || value.compareTo(largest) > 0 ? value : largest;
    }

    private static <E> E requireMaximum(E largest) {
        if (largest == null) {
            throw new IllegalArgumentException("Нельзя найти максимум в пустом массиве");
        }
        return largest;
    }
}
