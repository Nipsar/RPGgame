package Sorting_collections.Pitfalls;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args){

        // Подводный камень №1: Ошибка UnsupportedOperationException
        // List<Integer> numbers = List.of(5, 3, 9, 1); // здесь list это не изменяемый список
        // numbers.sort(Comparator.naturalOrder());     // сортировка пытаеться именить список list

        // Подводный камень №2: Навечно твой NullPointerException
        // List<String> names = Arrays.asList("Анна", null, "Иван"); // список с null
        // Collections.sort(names); // БУМ! Упадет на сравнении с null

        // Создаем список оценок (здесь есть null, и сам список неизменяемый!)
        List<Integer> grades = Arrays.asList(5, 4, null, 3, 5);

        grades.sort(Comparator.nullsFirst(Comparator.naturalOrder()));

        System.out.println("Отсортированные оценки: " + grades);

        // Подводный камень №3 (Бонусный 😈)
        // Сортировка по возрастанию (как бы)
        Comparator<Integer> badComparator = (a, b) -> a - b;
        // так нельзя сортировать всвези с огранисениями числа int

        grades.sort(Comparator.nullsFirst(Comparator.reverseOrder()));
        System.out.println("Отсортированные оценки: " + grades);

        // Подводный камень №4: Опасность reverseOrder() по цепочке
        grades.sort(Comparator.nullsFirst(Comparator.<Integer>naturalOrder()).reversed());
        System.out.println("Отсортированные оценки: " + grades);
    }

}
