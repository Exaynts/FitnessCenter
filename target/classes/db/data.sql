-- Начальное наполнение БД тестовыми данными

INSERT INTO trainers (id, full_name, specialization) VALUES
    (1, 'Алексей Смирнов', 'Кардио'),
    (2, 'Мария Иванова', 'Силовые тренировки'),
    (3, 'Дмитрий Петров', 'Йога');

INSERT INTO members (id, full_name, role, personal_manager) VALUES
    (101, 'Иван Петров', 'Обычный член клуба', NULL),
    (102, 'Анна Сидорова', 'VIP-член клуба', 'Елена Менеджер');