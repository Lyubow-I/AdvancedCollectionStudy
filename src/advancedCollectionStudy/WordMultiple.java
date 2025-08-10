package advancedCollectionStudy;

import java.util.*;
//На вход поступает массив строк, верните Map<String, Boolean>, где каждая отдельная
//строка является ключом, и ее значение равно true, если эта строка встречается в массиве
//2 или более раз. Пример:
//wordMultiple(["a", "b", "a", "c", "b"]) → {"a": true, "b": true, "c": false}
//wordMultiple(["c", "b", "a"]) → {"a": false, "b": false, "c": false}
//wordMultiple(["c", "c", "c", "c"]) → {"c": true}
public class WordMultiple {
    public static Map<String, Boolean> wordMultiple(String[] words) {
        // Создаем Map для подсчета количества вхождений
        Map<String, Integer> countMap = new HashMap<>();

        // Подсчитываем количество вхождений каждой строки
        for (String word : words) {
            countMap.put(word, countMap.getOrDefault(word, 0) + 1);
        }

        // Создаем итоговую Map
        Map<String, Boolean> result = new HashMap<>();

        // Заполняем результат: true если количество >= 2, иначе false
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            result.put(entry.getKey(), entry.getValue() >= 2);
        }

        return result;
    }

    public static void main(String[] args) {
        // Тестовые случаи
        System.out.println(wordMultiple(new String[]{"a", "b", "a", "c", "b"}));
        // Вывод: {a=true, b=true, c=false}

        System.out.println(wordMultiple(new String[]{"c", "b", "a"}));
        // Вывод: {a=false, b=false, c=false}

        System.out.println(wordMultiple(new String[]{"c", "c", "c", "c"}));
        // Вывод: {c=true}
    }
}

