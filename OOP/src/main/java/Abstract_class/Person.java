package Abstract_class;

public abstract class Person {
    private String name;

    public Person (String name) {
        this.name = name;
    }

    public abstract void makeSound();

    public String getName() {
        return name;
    }

}
