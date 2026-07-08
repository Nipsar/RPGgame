package UpcastingDowncasting;

class Device {
    public void turnOn() {
        System.out.println("Устройство включено");
    }
}

class Smartphone extends Device {
    @Override
    public void turnOn() {
        System.out.println("Смартфон приветствует вас на экране");
    }

    public void call() {
        System.out.println("Звоню другу...");
    }
}

public class Main {
    public static void main(String[] args) {

        // 1. Upcasting (Восходящее приведение)
        // Мы создаем Смартфон, но сохраняем его в переменную типа родителя (Device)
        Device myDevice = new Smartphone();

        // 2. Вызов переопределенного метода
        // На экран выведется: "Смартфон приветствует вас на экране"
        // Почему? Потому что в Java работает динамическое связывание — вызывается метод ТОГО объекта,
        // который реально лежит в памяти (Smartphone), а не тип переменной.
        myDevice.turnOn();

        // 3. Попытка вызвать call() напрямую:
        // myDevice.call(); // Ошибка компиляции! Переменная типа Device ничего не знает про метод call().

        // 4. Downcasting (Нисходящее приведение) с проверкой безопасности
        if (myDevice instanceof Smartphone) {
            // Мы явно говорим Java: "Я уверен, что в переменной myDevice лежит Смартфон"
            Smartphone myPhone = (Smartphone) myDevice;

            // Теперь специфичный метод смартфона снова доступен!
            myPhone.call();
        }

    }
}
