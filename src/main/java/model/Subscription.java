package model;

import java.time.LocalDate;
import exceptions.*;

public class Subscription {
    private final SubscriptionType type;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private int visitsUsed;

    public Subscription(SubscriptionType type, LocalDate startDate, LocalDate endDate) {
        if (type == null) throw new IllegalArgumentException("Тип абонемента не может быть null");
        if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Некорректные даты абонемента");
        }
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.visitsUsed = 0;
    }

    public SubscriptionType getType() { return type; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getVisitsUsed() { return visitsUsed; }

    public boolean isExpired() {
        return LocalDate.now().isAfter(endDate);
    }

    public int getRemainingVisits() {
        return type.getMaxVisits() - visitsUsed;
    }

    public void registerVisit() throws exceptions.InsufficientVisitsException {
        if (isExpired()) {
            throw new exceptions.InsufficientVisitsException("Срок действия абонемента истек!");
        }
        if (visitsUsed >= type.getMaxVisits()) {
            throw new exceptions.InsufficientVisitsException(
                    "Исчерпан лимит посещений для абонемента \"" + type.getDisplayName() + "\"");
        }
        visitsUsed++;
    }
}