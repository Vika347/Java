import persons.*;
import inventory.*;
import enums.*;
import exceptions.*;
import record.ShootingResult;
import java.util.ArrayList;
import interfaces.*;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        try {
            //  СОЗДАЁМ ARRAYLIST ДЛЯ ПРЕДМЕТОВ
            List<UsableItem> inventory = new ArrayList<>();

            // Создаём предметы
            Bullet bullets = new Bullet(".50", 3);
            Rifle rifle = new Rifle("Мушкет", bullets);
            Ship ship = new Ship("ЧЕРНАЯ ЖЕМЧУЖИНА", 100);

            // Добавляем предметы в ArrayList
            inventory.add(bullets);
            inventory.add(rifle);
            inventory.add(ship);

            // Создание персонажей
            RobinsonCrusoe robinson = new RobinsonCrusoe("Робинзон");
            Captain captain = new Captain("Капитан");
            Mutineer mutineer1 = new Mutineer("Мятежник 1", CourageLevel.BRAVE);
            Mutineer mutineer2 = new Mutineer("Мятежник 2", CourageLevel.COWARDLY);

            // Изменение состояния объектов
            System.out.println("   " + robinson);
            System.out.println("   " + captain);
            System.out.println("   " + mutineer1);
            System.out.println("   " + mutineer2);

            System.out.println("Всего предметов: " + inventory.size());
            for (int i = 0; i < inventory.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + inventory.get(i));
            }

            // Робинзон принимает решение
            robinson.makeDecision();

            // Капитан принимает решение
            captain.makeDecision();

            // Действия в зависимости от решения
            Random random = new Random();
            if (captain.wantsToAttack() == Boolean.TRUE) {
                System.out.println("\n=== НАЧАЛО БОЯ ===");

                // Используем предметы из инвентаря
                System.out.println("Подготовка оружия:");
                try {
                    // Используем метод use() через интерфейс (полиморфизм)
                    for (UsableItem item : inventory) {
                        if (item instanceof Rifle) {
                            System.out.print("Заряжаем ружье: ");
                            item.use(); // Полиморфный вызов
                        }
                    }

                    // Стреляем
                    rifle.shoot();

                } catch (Exception e) {
                    System.out.println("Ошибка при заряжании: " + e.getMessage());
                }

                // Создаем и используем record
                System.out.println("РЕЗУЛЬТАТЫ СТРЕЛЬБЫ :");
                ShootingResult shot = new ShootingResult(true, "Робинзон", "Мятежник 1", "пуля .50");
                System.out.println("   Результат: " + shot.shooterName() + " -> " +
                        shot.targetName() + " = " + (shot.success() ? "попал" : "промах"));

                // Мятежник получает урон (может умереть)
                if (random.nextDouble() > 0.5) {
                    mutineer1.die();
                }

            } else {
                System.out.println(" УПЛЫТИЕ :");
                captain.manageShip();

                // Используем корабль из инвентаря
                System.out.println("Используем корабль из инвентаря:");
                for (UsableItem item : inventory) {
                    if (item instanceof Ship) {
                        System.out.print("Корабль отправляется: ");
                        item.use(); // Полиморфный вызов - ship.sail()
                    }
                }

                // Мятежники сбегают
                mutineer1.escape();
                mutineer2.escape();
            }

            // Проверка исключений
            System.out.println("ПРОВЕРКА ИСКЛЮЧЕНИЙ :");

            // DeadCharacterException (непроверяемое)
            try {
                Person test = new Captain("Тест");
                test.die();    // isAlive = false
                test.die();    // Исключение!
            } catch (DeadCharacterException e) {
                System.out.println("   1. DeadCharacterException: " + e.getMessage());
            }

            // NoAmmunitionException (проверяемое)
            try {
                System.out.println("\n   2. Проверка NoAmmunitionException:");
                Bullet empty = new Bullet(".50", 1);
                empty.use(1);  // count = 0
                empty.use(1);  // Должно выбросить исключение!
                System.out.println("   Пули израсходованы");
            } catch (NoAmmunitionException e) {
                System.out.println("   NoAmmunitionException: " + e.getMessage());
            }

            // Итоговое состояние объектов
            System.out.println("ИТОГОВОЕ СОСТОЯНИЕ :");
            System.out.println("   " + robinson);
            System.out.println("   " + captain);
            System.out.println("   " + mutineer1);
            System.out.println("   " + mutineer2);

            System.out.println("СОСТОЯНИЕ ИНВЕНТАРЯ :");
            for (UsableItem item : inventory) {
                System.out.println("   " + item);
            }

            System.out.println(" Робинзон выживает: " + robinson.getSurvivalDays() + " дней");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}