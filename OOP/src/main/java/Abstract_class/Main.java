package Abstract_class;

public class Main {
    public static void main(String[] args){
        Person artem = new Hero("Артём");

        System.out.println("Новый герой прибыл " + artem.getName());
        artem.makeSound();
    }
}
