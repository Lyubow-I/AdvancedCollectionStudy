package featuresOfWorkingWithJava8;

import java.util.Arrays;
import java.util.function.Predicate;

//Используя Predicate среди массива чисел вывести только те, которые являются
//положительными.
public class PositiveNumbersFilter {
    public static void main(String[] args) {
        // Исходный массив чисел
        Integer[] numbers = {-5, 3, 0, -8, 12, -1, 7, 0, 4};

        // Создаем предикат для проверки положительных чисел
        Predicate<Integer> isPositive = number -> number > 0;

        // Фильтруем массив и выводим только положительные числа
        System.out.println("Положительные числа:");
        Arrays.stream(numbers)
                .filter(isPositive)
                .forEach(System.out::println);
    }
}
