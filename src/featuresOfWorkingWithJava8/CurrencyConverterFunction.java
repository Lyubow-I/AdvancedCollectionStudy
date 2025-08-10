package featuresOfWorkingWithJava8;

import java.util.function.Function;
//Используя Function реализовать лямбду, которая будет принимать в себя строку в
//формате “*сумма* BYN”(через пробел, вместо *сумма* вставить любое значение), а
//возвращать сумму, переведенную сразу в доллары
public class CurrencyConverterFunction {
    public static void main(String[] args) {
        // Создаем функцию для конвертации
        Function<String, Double> convertToUSD = str -> {
            // Разбиваем строку по пробелу
            String[] parts = str.split(" ");

            // Получаем сумму и проверяем валюту
            double amount = Double.parseDouble(parts[0]);
            String currency = parts[1];

            // Проверяем корректность валюты
            if (!currency.equals("BYN")) {
                throw new IllegalArgumentException("Некорректная валюта");
            }

            // Курс BYN к USD (примерный, нужно использовать актуальный)
            final double EXCHANGE_RATE = 0.35; // 1 BYN = 0.35 USD

            // Конвертируем в USD
            return amount * EXCHANGE_RATE;
        };

        // Тестирование функции
        System.out.println(convertToUSD.apply("100 BYN"));  // 35.0
        System.out.println(convertToUSD.apply("250 BYN"));  // 87.5
        System.out.println(convertToUSD.apply("500 BYN"));  // 175.0
    }
}
