package kz.ektu.mwt.lab7.toleuzhanova.dina;

public interface Adoptable {
    void adopt(String ownerName);

    boolean isAdopted();

    String getOwnerName();
}
