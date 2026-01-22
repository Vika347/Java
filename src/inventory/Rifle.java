package inventory;

import interfaces.UsableItem;
import exceptions.NoAmmunitionException; // ДОБАВИТЬ ИМПОРТ
import java.util.Objects;

public class Rifle implements UsableItem {
    private String model;           // модель ружья
    private Bullet bulletSupply;    // запас пуль
    private boolean isLoaded;       // состояние: заряжено ли

    // Конструктор
    public Rifle(String model, Bullet bulletSupply) {
        this.model = model;
        this.bulletSupply = bulletSupply; // связываем ружье с пулями
        this.isLoaded = false; // по умолчанию не заряжено
    }

    // Реализация интерфейса UsableItem: использование = зарядка
    @Override
    public void use() {
        try {
            load(); // "использовать" ружье = зарядить его
        } catch (NoAmmunitionException e) {
            System.out.println(e.getMessage());
        }
    }

    // Реализация интерфейса UsableItem: имя предмета
    @Override
    public String getName() {
        return "Ружьё " + model;
    }

    // Метод зарядки (изменяет состояние) - Добавляем выброс исключений
    public void load() throws NoAmmunitionException {
        if (isLoaded) {
            System.out.println(model + " уже заряжено");
            return;
        }

        // Проверяем наличие пуль
        if (bulletSupply != null && bulletSupply.getCount() > 0) {
            // Используем 1 пулю из запаса - может выбросить исключение
            bulletSupply.use(1);
            // Изменяем состояние ружья
            isLoaded = true;
            System.out.println(model + " заряжено");
        } else {
            throw new NoAmmunitionException("Нет пуль для " + model);
        }
    }

    // Метод стрельбы (изменяет состояние)
    public void shoot() {
        if (!isLoaded) {
            System.out.println(model + " не заряжено!");
            return;
        }

        // Изменяем состояние: разряжаем ружье
        isLoaded = false;

        System.out.println("БАХ! " + model + " выстрелил");
        System.out.println("Состояние: " + this);
    }

    // equals(): два ружья равны, если одинаковая модель
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rifle rifle = (Rifle) o;
        return Objects.equals(model, rifle.model);
    }

    // hashCode(): на основе модели
    @Override
    public int hashCode() {
        return Objects.hash(model);
    }

    // toString(): полное описание состояния
    @Override
    public String toString() {
        String status = isLoaded ? "заряжено" : "не заряжено";
        String ammoInfo = (bulletSupply != null) ?
                bulletSupply.toString() : "нет пуль";
        return "Ружье " + model + " [" + status + "], " + ammoInfo;
    }
}