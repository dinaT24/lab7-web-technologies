package kz.ektu.mwt.lab7.toleuzhanova.dina;

import java.util.List;
import java.util.Scanner;

public class ShelterApp {
    private static Scanner scanner = new Scanner(System.in);
    private static Shelter shelter = new Shelter();

    public static void main(String[] args) {
        loadAnimals();

        System.out.println("Добро пожаловать в приют для животных!");
        System.out.print("Введите ваше имя: ");
        String userName = scanner.nextLine().trim();
        while (userName.isEmpty()) {
            System.out.print("Имя не может быть пустым. Введите ваше имя: ");
            userName = scanner.nextLine().trim();
        }

        String type = askType();

        boolean running = true;
        while (running) {
            printMenu(type);
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        showByType(type);
                        break;
                    case 2:
                        type = askType();
                        break;
                    case 3:
                        printList("Все доступные животные:", shelter.getAvailableAnimals());
                        break;
                    case 4:
                        adopt(userName);
                        break;
                    case 5:
                        printAdopted();
                        break;
                    case 0:
                        running = false;
                        System.out.println("До свидания, " + userName + "!");
                        break;
                    default:
                        System.out.println("Ошибка: пункта " + choice + " нет в меню");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите номер пункта меню цифрой");
            }
        }
    }

    // предзагрузка данных: 15 кошек и 15 собак
    private static void loadAnimals() {
        shelter.addAnimal(new Cat(1, "Барсик", 2, "британская"));
        shelter.addAnimal(new Cat(2, "Мурка", 4, "беспородная"));
        shelter.addAnimal(new Cat(3, "Пушок", 1, "шотландская вислоухая"));
        shelter.addAnimal(new Cat(4, "Снежок", 3, "персидская"));
        shelter.addAnimal(new Cat(5, "Рыжик", 5, "беспородная"));
        shelter.addAnimal(new Cat(6, "Луна", 2, "сиамская"));
        shelter.addAnimal(new Cat(7, "Тигра", 6, "мейн-кун"));
        shelter.addAnimal(new Cat(8, "Зефир", 1, "сфинкс"));
        shelter.addAnimal(new Cat(9, "Маркиз", 4, "русская голубая"));
        shelter.addAnimal(new Cat(10, "Соня", 3, "бенгальская"));
        shelter.addAnimal(new Cat(11, "Феликс", 7, "беспородная"));
        shelter.addAnimal(new Cat(12, "Ася", 2, "абиссинская"));
        shelter.addAnimal(new Cat(13, "Граф", 5, "британская"));
        shelter.addAnimal(new Cat(14, "Милка", 1, "рэгдолл"));
        shelter.addAnimal(new Cat(15, "Тиша", 8, "беспородная"));
        shelter.addAnimal(new Dog(16, "Шарик", 3, "дворняжка"));
        shelter.addAnimal(new Dog(17, "Бобик", 5, "овчарка"));
        shelter.addAnimal(new Dog(18, "Лайма", 2, "лабрадор"));
        shelter.addAnimal(new Dog(19, "Рекс", 4, "доберман"));
        shelter.addAnimal(new Dog(20, "Тайсон", 6, "алабай"));
        shelter.addAnimal(new Dog(21, "Белка", 1, "хаски"));
        shelter.addAnimal(new Dog(22, "Джек", 7, "джек-рассел-терьер"));
        shelter.addAnimal(new Dog(23, "Чарли", 2, "корги"));
        shelter.addAnimal(new Dog(24, "Буран", 3, "самоед"));
        shelter.addAnimal(new Dog(25, "Найда", 5, "дворняжка"));
        shelter.addAnimal(new Dog(26, "Арчи", 1, "бигль"));
        shelter.addAnimal(new Dog(27, "Грета", 4, "золотистый ретривер"));
        shelter.addAnimal(new Dog(28, "Тузик", 8, "дворняжка"));
        shelter.addAnimal(new Dog(29, "Джесси", 2, "бордер-колли"));
        shelter.addAnimal(new Dog(30, "Барон", 6, "ротвейлер"));
    }

    // ввод желаемого типа животного, повторяется до корректного значения
    private static String askType() {
        while (true) {
            System.out.print("Какое животное вы хотите? Введите тип " + shelter.getTypes() + ": ");
            String input = scanner.nextLine();
            try {
                return shelter.checkType(input);
            } catch (InvalidAnimalTypeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu(String type) {
        System.out.println();
        System.out.println("===== Меню (выбранный тип: " + type + ") =====");
        System.out.println("1. Показать доступных животных выбранного типа");
        System.out.println("2. Выбрать другой тип животного");
        System.out.println("3. Показать всех доступных животных");
        System.out.println("4. Усыновить животное");
        System.out.println("5. Список усыновлённых животных");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    private static void showByType(String type) {
        try {
            List<Animal> list = shelter.filterByType(type);
            printList("Доступные животные (" + type + "):", list);
        } catch (InvalidAnimalTypeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void adopt(String userName) {
        System.out.print("Введите номер животного: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Animal animal = shelter.adoptAnimal(id, userName);
            System.out.println("Поздравляем! " + animal.getName() + " теперь живёт у вас. "
                    + animal.getName() + " говорит: " + animal.makeSound());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: номер животного должен быть целым числом");
        } catch (AnimalNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printAdopted() {
        List<Animal> adopted = shelter.getAdoptedAnimals();
        if (adopted.isEmpty()) {
            System.out.println("Пока никто не усыновлён");
            return;
        }
        System.out.println("Усыновлённые животные:");
        for (Animal animal : adopted) {
            System.out.println(animal + " - хозяин: " + animal.getOwnerName());
        }
    }

    private static void printList(String title, List<Animal> list) {
        System.out.println(title);
        if (list.isEmpty()) {
            System.out.println("Нет доступных животных");
            return;
        }
        for (Animal animal : list) {
            System.out.println(animal);
        }
    }
}
