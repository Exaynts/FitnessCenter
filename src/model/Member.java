package model;

import java.util.Objects;

public abstract class Member extends Person {
    private Subscription subscription; // Теперь вместо типа и счетчика храним объект

    public Member(int id, String fullName, Subscription subscription) {
        super(id, fullName);
        if (subscription == null) throw new IllegalArgumentException("Абонемент не может быть null");
        this.subscription = subscription;
    }

    public Subscription getSubscription() { return subscription; }

    public void setSubscription(Subscription subscription) {
        if (subscription == null) throw new IllegalArgumentException("Абонемент не может быть null");
        this.subscription = subscription;
    }

    @Override
    public String getRole() { return "Член клуба"; }
}