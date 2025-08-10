package advancedCollectionStudy;

import java.util.*;
//На вход поступает массив непустых строк, создайте и верните Map<String,
//String> следующим образом: для каждой строки добавьте ее первый символ в
//качестве ключа с последним символом в качестве значения. Пример:
//pairs(["code", "bug"]) → {"b": "g", "c": "e"}
//pairs(["man", "moon", "main"]) → {"m": "n"}
//pairs(["man", "moon", "good", "night"]) → {"g": "d", "m": "n", "n": "t"}
public class StringPairs {
    public static Map<String, String> pairs(String[] words) {
        Map<String, String> result = new HashMap<>();

        for (String word : words) {
            // Проверяем, что строка не пустая
            if (word != null && !word.isEmpty()) {
                // Получаем первый и последний символ
                char firstChar = word.charAt(0);
                char lastChar = word.charAt(word.length() - 1);

                // Добавляем в Map
                result.put(String.valueOf(firstChar), String.valueOf(lastChar));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Тестовые случаи
        System.out.println(pairs(new String[]{"code", "bug"}));
        // Вывод: {b=g, c=e}

        System.out.println(pairs(new String[]{"man", "moon", "main"}));
        // Вывод: {m=n}

        System.out.println(pairs(new String[]{"man", "moon", "good", "night"}));
        // Вывод: {g=d, m=n, n=t}
    }
}

