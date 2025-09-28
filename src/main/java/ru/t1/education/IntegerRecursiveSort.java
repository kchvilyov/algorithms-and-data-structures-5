package ru.t1.education;

public class IntegerRecursiveSort implements ISort<IntegerElement> {

    @Override
    /**
     * Это рекурсивный(Recursive, Recurrent, Returnable, Вызывающий себя) способ,
     * поскольку он обращается сам к себе.
     */
    public void sort(IntegerElement[] elements, int leftIndex, int rightIndex) {
        //Переставляю все меньше или равны слева от осевого, больше справа от осевого
        if (leftIndex < rightIndex) {
            int pivotIndex = partition(elements, leftIndex, rightIndex);
            IntegerElement pivotElement = elements[pivotIndex];
            int leftNotSortedIndex = leftIndex;
            while (leftNotSortedIndex < pivotIndex) {
                if (pivotElement.compareTo(elements[pivotIndex - 1]) < 0) {
                    //если осевой элемент меньше правого несортированного
                    //меняю их местами
                    elements[pivotIndex] = elements[pivotIndex - 1];
                    elements[--pivotIndex] = pivotElement;
                } else if (pivotElement.compareTo(elements[leftNotSortedIndex]) < 0) {
                    //если осевой элемент меньше левого несортированного
                    //перекидываю левый несортированный элемент через осевой
                    elements[pivotIndex] = elements[leftNotSortedIndex];
                    //правый несортированный элемент ставлю на место левого
                    elements[leftNotSortedIndex] = elements[--pivotIndex];
                    elements[pivotIndex] = pivotElement; //можно сделать только в конце
                } else {
                    //осевой элемент больше левого несортированного
                    //сдвигаем левую границу
                    leftNotSortedIndex++;
                }
            }
            sort(elements, leftIndex, pivotIndex - 1);
            sort(elements, pivotIndex + 1, rightIndex);
        }
    }

    private int partition(IntegerElement[] elements, int leftIndex, int rightIndex) {
        return rightIndex;
    }
}
