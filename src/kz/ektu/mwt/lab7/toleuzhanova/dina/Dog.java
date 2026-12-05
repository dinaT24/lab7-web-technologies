package kz.ektu.mwt.lab7.toleuzhanova.dina;

public class Dog extends Animal {
    public Dog(int id, String name, int age, String breed) {
        super(id, name, age, breed);
    }

    @Override
    public String getType() {
        return "собака";
    }

    @Override
    public String makeSound() {
        return "Гав!";
    }
}
