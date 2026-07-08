package syntax.basics;

public class VariablesDemo {
    public static void main(String[] args) {
        // 1. Текстовый тип данных (String) — для имён, названий
        String heroName = "Артём";

        // 2. Целочисленные типы данных (int) — для здоровья, урона, золота
        int heroHealth = 100;
        int heroDamage = 15;
        int gold = 50;

        // 3. Логический тип (boolean) — принимает только true (истина) или false (ложь)
        boolean isAlive = true;

        // 4. Дробные числа (double) — например, для множителя критического удара
        double critMultiplier = 1.5;

        // Выводим начальное состояние в консоль
        System.out.println("--- Характеристики Героя ---");
        System.out.println("Имя: " + heroName);
        System.out.println("Здоровье: " + heroHealth);
        System.out.println("Базовый урон: " + heroDamage);
        System.out.println("Золото в кармане: " + gold + " монет.");
        System.out.println("Герой жив? " + isAlive);
        System.out.println("Множитель критического удара: x" + critMultiplier);
    }
}