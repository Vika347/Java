package main;

import persons.*;
import inventory.*;
import enums.*;
import exceptions.*;
import record.ShootingResult;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        try {
            // Создание объектов
            RobinsonCrusoe robinson = new RobinsonCrusoe("Робинзон");
            Captain captain = new Captain("Капитан");
            Mutineer mutineer1 = new Mutineer("Мятежник 1", CourageLevel.BRAVE);
            Mutineer mutineer2 = new Mutineer("Мятежник 2", CourageLevel.COWARDLY);

            // Изменение состояния объектов
            System.out.println(" Персонажи созданы:");
            System.out.println("   " + robinson);
            System.out.println("   " + captain);
            System.out.println("   " + mutineer1);
            System.out.println("   " + mutineer2);

            // Робинзон принимает решение
            System.out.println("Робинзон действует:");
            robinson.makeDecision(); // survivalDays++, выводит реплики

            // Капитан принимает решение
            System.out.println(" Капитан принимает решение:");
            captain.makeDecision(); // attackDecision = true/false

            // Действия в зависимости от решения
            if (captain.wantsToAttack() == Boolean.TRUE) {
                System.out.println("\n4. Начало боя:");

                // Создаем предметы
                Bullet bullets = new Bullet(".50", 5);
                Rifle rifle = new Rifle("Мушкет", bullets);

                // Используем предметы (изменяем их состояние)
                rifle.load();
                rifle.shoot();

                // Создаем и используем record
                ShootingResult shot = new ShootingResult(true, "Робинзон", "Мятежник", "пуля .50");
                System.out.println("   Результат: " + shot.shooterName() + " -> " +
                        shot.targetName() + " = " + shot.success());

                // Мятежник получает урон (может умереть)
                if (Math.random() > 0.5) {
                    mutineer1.die(); // isAlive = false
                }

            } else {
                System.out.println(" Уплытие:");
                captain.manageShip();

                // Создаем и используем корабль
                Ship ship = new Ship("ЧЕРНАЯ ЖЕМЧУЖИНА", 100);
                ship.sail(); // Используем предмет

                // Мятежники сбегают
                mutineer1.escape(); // hasEscaped = true
                mutineer2.escape(); // hasEscaped = true
            }

            // Поверка исключений
            System.out.println("Проверка исключений:");

            // DeadCharacterException (непроверяемое)
            try {
                Person test = new Captain("Тест");
                test.die();    // isAlive = false
                test.die();    // Исключение!
            } catch (DeadCharacterException e) {
                System.out.println("   " + e.getMessage());
            }

            // NoAmmunitionException (проверяемое)
            try {
                Bullet empty = new Bullet(".50", 1);
                empty.use(1);  // count = 0
                empty.use(1);  // count останется 0, но исключения нет
                System.out.println("   Пули израсходованы");
            } catch (Exception e) {
                System.out.println("   " + e.getMessage());
            }

            // 4. ИТОГОВОЕ СОСТОЯНИЕ ОБЪЕКТОВ
            System.out.println(" Итоговое состояние:");
            System.out.println("   " + robinson);
            System.out.println("   " + captain);
            System.out.println("   " + mutineer1);
            System.out.println("   " + mutineer2);
            System.out.println("   Робинзон выживает: " + robinson.getSurvivalDays() + " дней");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}