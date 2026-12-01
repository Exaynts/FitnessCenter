package main.java.scenarios;

import main.java.config.AppConfig;
import main.java.presentation.FitnessController;
import main.java.model.Member;
import main.java.model.RegularMember;
import main.java.model.Subscription;
import main.java.model.SubscriptionType;
import main.java.exceptions.MemberNotFoundException;

import java.time.LocalDate;

public class scenario1 {
    public static void main(String[] args) {
        System.out.println("=== Сценарий 1: Покупка абонемента и регистрация клиента ===");

        // 1. Инициализация приложения через слой Config
        FitnessController controller = AppConfig.createApplication();

        // 2. Подготовка данных
        SubscriptionType type = SubscriptionType.STANDARD;
        Subscription subscription = new Subscription(type, LocalDate.now(), LocalDate.now().plusMonths(1));
        Member newMember = new RegularMember(101, "Иван Петров", subscription);

        System.out.println("Администратор оформляет абонемент \"" + type.getDisplayName() +
                "\" для клиента: " + newMember.getFullName());

        // 3. Вызов через Контроллер (Слой Presentation)
        controller.registerMember(newMember);
        System.out.println("Клиент успешно добавлен в базу.");

        // 4. Проверка результата
        try {
            Member found = controller.getMemberInfo(101);
            System.out.println("Проверка базы: найден " + found.getFullName() +
                    " с абонементом " + found.getSubscription().getType().getDisplayName());
        } catch (MemberNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}