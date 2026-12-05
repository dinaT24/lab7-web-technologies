package kz.ektu.mwt.lab7.toleuzhanova.dina;

// исключение: выбранного животного нет среди доступных
public class AnimalNotFoundException extends Exception {
    public AnimalNotFoundException(String message) {
        super(message);
    }
}