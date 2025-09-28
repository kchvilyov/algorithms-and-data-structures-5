package ru.t1.education;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class QuickSortTest {

    @Test
    public void testQuickSortWithSmallArray() {
        ISort<IntegerElement> quickSort = new QuickSort();
        IntegerElement[] array = {new IntegerElement(5), new IntegerElement(2), new IntegerElement(8), new IntegerElement(3)};
        IntegerElement[] expected = {new IntegerElement(2), new IntegerElement(3), new IntegerElement(5), new IntegerElement(8)};
        quickSort.sort(array, 0, array.length - 1);
        assertArrayEquals(expected, array);
    }

    @Test
    public void testQuickSortWithMediumArray() {
        ISort<IntegerElement> quickSort = new QuickSort();
        IntegerElement[] array = {new IntegerElement(5), new IntegerElement(2), new IntegerElement(8), new IntegerElement(3),
                new IntegerElement(4), new IntegerElement(5), new IntegerElement(6), new IntegerElement(7), new IntegerElement(8)};
        IntegerElement[] expected = {new IntegerElement(2), new IntegerElement(3), new IntegerElement(4), new IntegerElement(5),
                new IntegerElement(5), new IntegerElement(6), new IntegerElement(7), new IntegerElement(8), new IntegerElement(8)};
        quickSort.sort(array, 0, array.length - 1);
        assertArrayEquals(expected, array);
    }

    @Test
    public void testQuickSortWithRandomArray() {
        ISort<IntegerElement> quickSort = new QuickSort();
        IntegerElement[] array = randomGenerateArray(10, 10);
        IntegerElement[] sortedArray = array.clone();
        quickSort.sort(sortedArray, 0, sortedArray.length - 1);
        Arrays.sort(array, IntegerElement::compareTo);
        assertArrayEquals(array, sortedArray);
    }

    private static IntegerElement[] randomGenerateArray(int length, int maxValue) {
        IntegerElement[] array = new IntegerElement[length];
        for (int i = 0; i < length; i++) {
            array[i] = new IntegerElement((int) (Math.random() * (maxValue + 1)));
        }
        return array;
    }
}
