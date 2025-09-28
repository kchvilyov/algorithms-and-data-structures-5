package ru.t1.education;

import java.util.Objects;

public class IntegerElement implements IElement {
    Integer value;
    int primaryIndex = 0; // Индекс элемента в первоначальном массиве

    /**
     * Конструктор класса IntegerElement.
     *  @param value Значение элемента.
     */
    public IntegerElement(Integer value) {
        this.value = value;
    }

    public static void savePrimaryIndex(IntegerElement[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i].primaryIndex = i; // Сохраняем индекс элемента в первоначальном массиве
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IntegerElement that = (IntegerElement) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    /**
     * Сравниваем значение этого элемента с искомым другим передаваемым в методе.
     * @param another - другой элемент для сравнения.
     * @return ПОЛОЖИТЕЛЬНОЕ число, если этот элемент БОЛЬШЕ ДРУГОГО,
     *   ОТРИЦАТЕЛЬНОЕ число, если этот элемент МЕНЬШЕ ДРУГОГО,
     *   и НОЛЬ, если они РАВНЫ.
     */
    @Override
    public int compareTo(IElement another) {
        // Проверка на null для предотвращения NullPointerException
        if (value == null || another == null) {
            throw new IllegalArgumentException("Elements cannot be null");
        }
        // Приведение типа к IntegerElement, если известно, что another является IntegerElement
        if (!(another instanceof IntegerElement antherElement)) {
            throw new IllegalArgumentException("Object must be an instance of IntegerElement");
        }
        return value.compareTo(antherElement.value);
    }

    @Override
    public String toString() {
        return value + "/" + primaryIndex;
    }
}
