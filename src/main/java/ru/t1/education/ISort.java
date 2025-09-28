package ru.t1.education;

public interface ISort<T extends IElement> {
    void sort(T[] elements, int leftIndex, int rightIndex);
}
