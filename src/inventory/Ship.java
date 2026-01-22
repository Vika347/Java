package inventory;

import interfaces.UsableItem;
import java.util.Objects;

public class Ship implements UsableItem {
    private String name;    // название корабля
    private int health;     // прочность
    private boolean isSunk; // состояние: затонул ли

    // Конструктор
    public Ship(String name, int health) {
        this.name = name;
        this.health = health;
        this.isSunk = false; // по умолчанию на плаву
    }

    // Реализация интерфейса UsableItem: использование = плавание
    @Override
    public void use() {
        sail(); // "использовать" корабль = плыть
    }

    // Реализация интерфейса UsableItem: имя предмета
    @Override
    public String getName() {
        return "Корабль " + name;
    }

    // Метод плавания
    public void sail() {
        if (isSunk) {
            System.out.println(name + " не может плыть - он затонул!");
            return;
        }
        System.out.println(name + " плывёт по морю");
    }

    // Метод получения урона (изменяет состояние)
    public void takeDamage(int damage) {
        if (isSunk) {
            System.out.println(name + " уже затонул!");
            return;
        }

        // Изменяем состояние: уменьшаем здоровье
        health -= damage;
        System.out.println(name + " получил урон " + damage + ". Здоровье: " + health);

        // Проверяем, не затонул ли
        if (health <= 0) {
            health = 0;
            isSunk = true; // изменяем состояние
            System.out.println(name + " затонул!");
        }
    }

    // equals(): два корабля равны, если одинаковое название
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ship ship = (Ship) o;
        return Objects.equals(name, ship.name);
    }

    // hashCode(): на основе названия
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    // toString(): описание состояния корабля
    @Override
    public String toString() {
        String status = isSunk ? "затонул" : "на плаву";
        return "Корабль " + name + " [" + status + ", здоровье: " + health + "]";
    }

    // Дополнительные геттеры (опционально)
    public String getNameOnly() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public boolean isSunk() {
        return isSunk;
    }
}