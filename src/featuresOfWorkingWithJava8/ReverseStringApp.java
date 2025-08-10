package featuresOfWorkingWithJava8;

import java.util.Scanner;
import java.util.function.Supplier;

//Используя Supplier написать метод, который будет возвращать введенную с консоли
//строку задом наперед.
public class ReverseStringApp {
    public static void main(String[] args) {
        // Создаем Supplier для получения обратной строки
        Supplier<String> reverseStringSupplier = () -> {
            try (Scanner scanner = new Scanner(System.in)) {
                // Считываем строку с консоли
                String input = scanner.nextLine();

                // Обрабатываем строку
                return new StringBuilder(input).reverse().toString();
            }
        };

        // Используем Supplier
        System.out.println("Введите строку:");
        String reversed = reverseStringSupplier.get();
        System.out.println("Перевернутая строка: " + reversed);
    }
}
