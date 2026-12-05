package kz.ektu.mwt.lab7.toleuzhanova.dina;

// исключение: введён тип животного, которого нет в приюте
public class InvalidAnimalTypeException extends Exception {
    public InvalidAnimalTypeException(String message) {
        super(message);
    }
}
