package main.java.model;

// Класс обычного участника клуба

public class RegularMember extends Member {
    public RegularMember(int id, String name, Subscription subscription) {
        super(id, name, subscription);
    }

    @Override
    public String getRole() { return "Обычный член клуба"; }
}