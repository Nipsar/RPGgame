package Interfaces;

interface Switchable {
    void turnOn();
    void turnOff();
}


class LightBulb implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("лампочка загоряелась ярким светом");
    }

    @Override
    public void turnOff() {
        System.out.println("Лампочка погасла");
    }
}

class Radio implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Радио играет любимую музыку");
    }

    @Override
    public void turnOff() {
        System.out.println("Радио выключелось, в комнате тишена");
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Switchable lamp = new LightBulb();
        Switchable myRadio = new Radio();

        lamp.turnOn();
        lamp.turnOff();

        myRadio.turnOn();
        myRadio.turnOff();
    }
}
