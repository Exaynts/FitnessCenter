package main.java.model;

public enum SubscriptionType {
    BASIC("Базовый", 10),
    STANDARD("Стандартный", 25),
    VIP("VIP (безлимит)", Integer.MAX_VALUE);

    private final String displayName;
    private final int maxVisits;

    SubscriptionType(String displayName, int maxVisits) {
        this.displayName = displayName;
        this.maxVisits = maxVisits;
    }
    public String getDisplayName() { return displayName; }
    public int getMaxVisits() { return maxVisits; }
}