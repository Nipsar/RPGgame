package syntax.rpg;

public class RpgBattle {
    public static void main(String[] args) {
        // Данные героя
        String heroName = "Артём";
        int heroDamage = 20;
        double critMultiplier = 1.5;

        // Данные монстра
        String monsterName = "Дикий Гоблин";
        int monsterHealth = 45;

        System.out.println("Вы встретили врага: " + monsterName + " (Здоровье: " + monsterHealth + ")");
        System.out.println(heroName + " заносит меч для удара...");

        // Шанс критического удара. Math.random() генерирует число от 0.0 до 1.0
        double randomChance = Math.random();
        int finalDamage;

        // НАЧАЛО ТВОЕГО ЗАДАНИЯ:
        // Напиши условие: если randomChance больше 0.5, то удар критический!
        // Тогда finalDamage должен быть равен (heroDamage * critMultiplier).
        // ВАЖНО: при умножении int на double получается double, не забудь привести к int: (int)(heroDamage * critMultiplier)
        // Иначе (в блоке else) finalDamage равен обычному heroDamage.

        if (randomChance > 0.5) {
            finalDamage = (int) (heroDamage * critMultiplier);
            System.out.println("КРИТИЧЕСКИЙ УДАР! Нанесено " + finalDamage + " урона!");
        } else {
            finalDamage = heroDamage;
            System.out.println("Обычный удар. Нанесено " + finalDamage + " урона.");
        }

        // Вычти finalDamage из monsterHealth и выведи остаток здоровья монстра на экран.
        monsterHealth = monsterHealth - finalDamage;
        System.out.println( monsterName + " осталось " + monsterHealth + " здоровья.");

        // КОНЕЦ ЗАДАНИЯ
    }
}