package kz.ektu.mwt.lab7.toleuzhanova.dina;

public class Cat extends Animal {
    public Cat(int id, String name, int age, String breed) {
        super(id, name, age, breed);
    }

    @Override
    public String getType() {
        return "кошка";
    }

    @Override
    public String makeSound() {
        return "Мяу!";
    }
}
