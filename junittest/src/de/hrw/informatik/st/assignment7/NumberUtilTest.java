package de.hrw.informatik.st.assignment7;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class NumberUtilTest {

    @Test
    void testIsNotZero_true() {
        assertTrue(NumberUtil.isNotZero(5));
    }

    @Test
    void testIsNotZero_false() {
        assertFalse(NumberUtil.isNotZero(0));
    }

    @Test
    void testContainsNegative_true() {
        Integer[] arr = {1, -2, 3};
        assertTrue(NumberUtil.containsNegativeNumber(arr));
    }

    @Test
    void testContainsNegative_false() {
        Integer[] arr = {1, 2, 3};
        assertFalse(NumberUtil.containsNegativeNumber(arr));
    }

    @Test
    void testGetMaximum_normal() {
        long[] arr = {1, 5, 3};
        assertEquals(5, NumberUtil.getMaximum(arr));
    }

    @Test
    void testGetMaximum_singleValue() {
        long[] arr = {7};
        assertEquals(7, NumberUtil.getMaximum(arr));
    }

    @Test
    void testGetMaximum_exception() {
        long[] arr = {};
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtil.getMaximum(arr));
    }

    @Test
    void testGetListWithoutDuplicates() {
        List<Integer> list = List.of(1, 2, 2, 3, 1);

        List<Integer> result = NumberUtil.getListWithoutDuplicates(list);

        assertEquals(List.of(1, 2, 3), result);
    }
}