package main.java.model;

import java.util.Objects;

// Абстрактный Person
public abstract class Person {
    private final int id;
    private String fullName;

    public Person(int id, String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("ФИО не может быть пустым!");
        }
        this.id = id;
        this.fullName = fullName;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("ФИО не может быть пустым!");
        }
        this.fullName = fullName;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " #" + id + " (" + fullName + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return id == person.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}