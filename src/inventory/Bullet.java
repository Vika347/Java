package inventory;

import interfaces.UsableItem;
import java.util.Objects;

public class Bullet implements UsableItem {
    private int count;      // количество пуль
    private String caliber; // калибр пуль

    // Конструктор
    public Bullet(String caliber, int count) {
        this.caliber = caliber;
        this.count = count;
    }

    // Реализация интерфейса UsableItem: метод use()
    @Override
    public void use() {
        use(1); // вызываем существующий метод с параметром
    }

    // Реализация интерфейса UsableItem: имя предмета
    @Override
    public String getName() {
        return "Пули калибра " + caliber;
    }

    // Существующий метод use() с параметром
    public void use(int amount) {
        // Запоминаем старое состояние
        int oldCount = this.count;
        // Изменяем состояние: уменьшаем количество
        this.count = Math.max(0, this.count - amount);


        if (oldCount != this.count) {
            System.out.println("Использовано " + (oldCount - this.count) +
                    " пуль калибра " + caliber +
                    ". Осталось: " + this.count);
        }
    }

    // Геттер для доступа к количеству пуль
    public int getCount() {
        return count;
    }

    // equals(): два объекта Bullet равны, если одинаковый калибр
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // это один и тот же объект
        if (o == null || getClass() != o.getClass()) return false; // проверка типа
        Bullet bullet = (Bullet) o; // преобразование типа
        return Objects.equals(caliber, bullet.caliber); // сравнение по калибру
    }

    // hashCode(): должен быть согласован с equals()
    @Override
    public int hashCode() {
        return Objects.hash(caliber); // хэш-код на основе калибра
    }

    // toString(): строковое представление объекта
    @Override
    public String toString() {
        return "Пули " + caliber + " (" + count + " шт)";
    }
}