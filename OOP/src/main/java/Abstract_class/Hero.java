package Abstract_class;

public class Hero extends Person{

    public Hero(String name){
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Все за мной! ");
    }
}
