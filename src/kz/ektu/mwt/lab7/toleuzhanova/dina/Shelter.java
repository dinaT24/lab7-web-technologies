package kz.ektu.mwt.lab7.toleuzhanova.dina;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Shelter {
    // все животные приюта, ключ - номер животного
    private Map<Integer, Animal> animals = new HashMap<>();
    // животные, сгруппированные по типу: "кошка" -> список, "собака" -> список
    private Map<String, List<Animal>> animalsByType = new HashMap<>();
    // типы животных, которые есть в приюте (без повторов)
    private Set<String> types = new LinkedHashSet<>();
    // список усыновлённых животных
    private List<Animal> adoptedAnimals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animals.put(animal.getId(), animal);
        types.add(animal.getType());
        if (!animalsByType.containsKey(animal.getType())) {
            animalsByType.put(animal.getType(), new ArrayList<>());
        }
        animalsByType.get(animal.getType()).add(animal);
    }

    public Set<String> getTypes() {
        return types;
    }

    // проверяет, что такой тип есть в приюте, и возвращает его в нижнем регистре
    public String checkType(String type) throws InvalidAnimalTypeException {
        String normalized = type.trim().toLowerCase();
        if (!types.contains(normalized)) {
            throw new InvalidAnimalTypeException("Тип \"" + type.trim() + "\" не найден. Доступные типы: " + types);
        }
        return normalized;
    }

    // фильтрация: возвращает доступных (не усыновлённых) животных заданного типа
    public List<Animal> filterByType(String type) throws InvalidAnimalTypeException {
        String checkedType = checkType(type);
        List<Animal> result = new ArrayList<>();
        for (Animal animal : animalsByType.get(checkedType)) {
            if (!animal.isAdopted()) {
                result.add(animal);
            }
        }
        return result;
    }

    public List<Animal> getAvailableAnimals() {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : animals.values()) {
            if (!animal.isAdopted()) {
                result.add(animal);
            }
        }
        result.sort((a, b) -> a.getId() - b.getId());
        return result;
    }

    // усыновление животного по номеру
    public Animal adoptAnimal(int id, String ownerName) throws AnimalNotFoundException {
        Animal animal = animals.get(id);
        if (animal == null) {
            throw new AnimalNotFoundException("Животного с номером " + id + " нет в приюте");
        }
        if (animal.isAdopted()) {
            throw new AnimalNotFoundException("Животное с номером " + id + " уже усыновлено ("
                    + animal.getOwnerName() + ")");
        }
        animal.adopt(ownerName);
        adoptedAnimals.add(animal);
        return animal;
    }

    public List<Animal> getAdoptedAnimals() {
        return adoptedAnimals;
    }
}