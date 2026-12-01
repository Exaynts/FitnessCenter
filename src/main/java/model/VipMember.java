package main.java.model;

public class VipMember extends Member {
    private final String personalManager;

    public VipMember(int id, String name, Subscription subscription, String personalManager) {
        super(id, name, subscription);
        if (personalManager == null || personalManager.trim().isEmpty()) {
            throw new IllegalArgumentException("Персональный менеджер не может быть пустым");
        }
        this.personalManager = personalManager;
    }

    public String getPersonalManager() { return personalManager; }

    @Override
    public String getRole() { return "VIP-член клуба"; }
}