package featuresOfWorkingWithJava8;

import java.util.function.Consumer;

public class CurrencyConverterConsumer {
    public static void main(String[] args) {
        // Создаем Consumer для конвертации и вывода
        Consumer<String> convertAndPrintUSD = str -> {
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

            // Конвертируем и выводим результат
            double usdAmount = amount * EXCHANGE_RATE;
            System.out.println(str + " = " + usdAmount + " USD");
        };

        // Тестирование Consumer
        convertAndPrintUSD.accept("100 BYN");  // Выведет: 100 BYN = 35.0 USD
        convertAndPrintUSD.accept("250 BYN");  // Выведет: 250 BYN = 87.5 USD
        convertAndPrintUSD.accept("500 BYN");  // Выведет: 500 BYN = 175.0 USD
    }
}
