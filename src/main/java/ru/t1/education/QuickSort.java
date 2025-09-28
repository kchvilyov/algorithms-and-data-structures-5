package ru.t1.education;

import java.util.Stack;

public class QuickSort implements ISort<IntegerElement> {

    @Override
    public void sort(IntegerElement[] elements, int leftIndex, int rightIndex) {
        Stack<Integer> stack = new Stack<>();

        // Инициализируем стек границами массива
        stack.push(leftIndex);
        stack.push(rightIndex);

        // Обрабатываем стек до тех пор, пока он не станет пустым
        while (!stack.isEmpty()) {
            // Извлекаем верхние границы из стека
            rightIndex = stack.pop();
            leftIndex = stack.pop();

            // Находим индекс нового опорного элемента
            // Опорный элемент уже находится на своём месте после вызова partition
            // и все элементы слева от него меньше или равны ему,
            // а все элементы справа больше него.
            int pivotIndex = partition(elements, leftIndex, rightIndex);

            // Если есть элементы слева от опорного, добавляем их границы в стек для последующей обработки
            if (pivotIndex - 1 > leftIndex) {
                stack.push(leftIndex);
                stack.push(pivotIndex - 1);
            }

            // Если есть элементы справа от опорного, добавляем их границы в стек для последующей обработки
            if (pivotIndex + 1 < rightIndex) {
                stack.push(pivotIndex + 1);
                stack.push(rightIndex);
            }
        }
    }

    private int partition(IntegerElement[] elements, int leftIndex, int rightIndex) {
        IntegerElement pivotElement = elements[rightIndex]; // Опорный элемент берём справа
        int lessOrEqualElementsRightIndex = leftIndex - 1; // Наибольший(Самый правый) индекс элементов, которые меньше или равен опорному

        //Сравниваем по очереди все элементы слева от опорного с опорным
        // и переставляем влево те, которые меньше или равны опорному.
        for (int currentIndex = leftIndex; currentIndex < rightIndex; currentIndex++) {
            // Если текущий элемент меньше или равен опорному
            if (elements[currentIndex].compareTo(pivotElement) <= 0) {
                lessOrEqualElementsRightIndex++;

                // Меняем местами elements[lessOrEqualElementsRightIndex] и elements[currentIndex]
                IntegerElement temp = elements[lessOrEqualElementsRightIndex];
                elements[lessOrEqualElementsRightIndex] = elements[currentIndex];
                elements[currentIndex] = temp;
            }
        }

        //Меняем местами первый больший элемент с опорным. Это может быть сам опорный элемент если не было больших чем опорный
        //Таким образом все элементы, меньшие или равные опорному, окажутся слева от него, а большие - справа.
        IntegerElement temp = elements[lessOrEqualElementsRightIndex + 1];
        elements[lessOrEqualElementsRightIndex + 1] = elements[rightIndex];
        elements[rightIndex] = temp;

        return lessOrEqualElementsRightIndex + 1; // Возвращаем индекс разделителя
    }
}
