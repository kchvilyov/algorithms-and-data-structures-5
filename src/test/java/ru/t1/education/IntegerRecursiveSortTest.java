package ru.t1.education;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

class IntegerRecursiveSortTest {

    @Test
    void sort() {
        ISort<IntegerElement> sort = new IntegerRecursiveSort();
        IntegerElement[] array = {new IntegerElement(5), new IntegerElement(2), new IntegerElement(8), new IntegerElement(3)};
        sortAndTestArray(array, sort);

        array = new IntegerElement[]{new IntegerElement(5), new IntegerElement(2), new IntegerElement(8), new IntegerElement(3),
                new IntegerElement(4), new IntegerElement(5), new  IntegerElement(6), new IntegerElement(7), new IntegerElement(8)};
        sortAndTestArray(array, sort);

        array = randomGenerateArray(10, 10);
        sortAndTestArray(array, sort);

        array = randomGenerateArray(100, 100);
        sortAndTestArray(array, sort);

        array = randomGenerateArray(1000, 100);
        sortAndTestArray(array, sort);

        array = randomGenerateArray(10000, 100);
        sortAndTestArray(array, sort);
    }

    private static void sortAndTestArray(IntegerElement[] array, ISort<IntegerElement> sort) {
        IntegerElement.savePrimaryIndex(array);
        System.out.println("Было: " + Arrays.toString(array));
        sort.sort(array, 0, array.length - 1);
        System.out.println("Стало:" + Arrays.toString(array));
        testSortedResult(array);
    }

    private static IntegerElement[] randomGenerateArray(int length, int maxValue) {
        IntegerElement[] array = new IntegerElement[length];
        for (int i = 0; i < length; i++) {
            array[i] = new IntegerElement((int) (Math.random() * (maxValue + 1)));
        }
        return array; // Не забудьте вернуть массив после его заполнения случайными значениями
    }

    private static void testSortedResult(IntegerElement[] array) {
        IntegerElement previous = null;
        int errorsCount = 0;
        int orderViolationCount = 0;
        for (IntegerElement element : array) {
            if (previous != null) {
                if (previous.compareTo(element) > 0) {
                    System.out.println("\u001B[31mОшибка " + ++errorsCount +": массив не отсортирован. Величина предыдущего:" + previous.value + " больше текущего:" + element.value + "\u001B[0m");
                }
                if (previous.compareTo(element) == 0 &&  previous.primaryIndex > element.primaryIndex) {
                    ++orderViolationCount;
                }
            }
            previous = element;
        }
        System.out.println("Длина массива:" + array.length + " Ошибок:" + errorsCount + " Нарушений первичного порядка:" + orderViolationCount);
        Assertions.assertEquals(0, errorsCount);
    }
}