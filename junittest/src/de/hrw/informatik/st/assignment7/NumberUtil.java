package de.hrw.informatik.st.assignment7;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to process numbers.
 */
public class NumberUtil {
    /**
     * Returns whether a number is not zero.
     * @param value value
     * @return true iff the number is not zero, false otherwise
     */
    public static boolean isNotZero(int value) {
        return value != 0;
    }

    /**
     * Returns whether an array of integers contains a negativ number.
     * @param array array
     * @return true if the array contains a negative number, false otherwise
     */
    public static boolean containsNegativeNumber(Integer[] array) {
        for(var number : array) {
            if(number < 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the maximum of an array of long values.
     * @param array array of long values
     * @return maximum value
     * @throws IllegalArgumentException if array is empty
     */
    public static long getMaximum(long[] array) {
        if(array.length == 0) {
            throw new IllegalArgumentException("List is empty.");
        }
        Long maximum = null;
        for(var number : array) {
            if(maximum == null || number > maximum) {
                maximum = number;
            }
        }
        return maximum;
    }

    /**
     * Returns a variant of a list that does not contain duplicates.
     * @param list list
     * @return list without duplicates
     * @param <T> generic parameter for list items
     */
    public static <T> List<T> getListWithoutDuplicates(List<T> list) {
        var result = new ArrayList<T>();
        for(var item : list) {
            if(!result.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }
}
