package featuresOfWorkingWithJava8;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

//Пользователь вводит в консоль дату своего рождения. Программа должна вернуть дату,
//когда пользователю исполнится 100 лет. Использовать Date/Time API
public class CentenaryCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Форматировщик для ввода даты
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.println("Введите дату рождения в формате дд.мм.гггг:");

        try {
            // Считываем дату рождения
            String inputDate = scanner.nextLine();
            LocalDate birthDate = LocalDate.parse(inputDate, formatter);

            // Вычисляем дату 100-летия
            LocalDate centenaryDate = birthDate.plusYears(100);

            // Форматируем результат
            String result = centenaryDate.format(formatter);

            System.out.println("Вам исполнится 100 лет: " + result);
        } catch (DateTimeParseException e) {
            System.out.println("Ошибка: Неверный формат даты. Используйте формат дд.мм.гггг");
        }
    }
}
