package kz.ektu.mwt.lab7.toleuzhanova.dina;

public abstract class Animal implements Adoptable {
    private int id;
    private String name;
    private int age;
    private String breed;
    private String ownerName;

    public Animal(int id, String name, int age, String breed) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    // тип животного: "кошка" или "собака", реализуется в наследниках
    public abstract String getType();

    // звук, который издаёт животное, у каждого наследника свой
    public abstract String makeSound();

    @Override
    public void adopt(String ownerName) {
        this.ownerName = ownerName;
    }

    @Override
    public boolean isAdopted() {
        return ownerName != null;
    }

    @Override
    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public String toString() {
        return "№" + id + " " + getType() + " " + name + ", возраст: " + age + ", порода: " + breed;
    }
}
