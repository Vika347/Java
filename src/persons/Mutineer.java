package persons;

import enums.CourageLevel;
import enums.Faction;

public class Mutineer extends Person {
    // характеристики
    private boolean hasEscaped;

    // конструктор
    public Mutineer(String name, CourageLevel courage) {
        super(name, courage, Faction.MUTINEER);
        this.hasEscaped = false;
    }

    @Override
    public void makeDecision() {
        // Мятежник принимает решение в зависимости от уровня мужества
        if (getCourage() == CourageLevel.COWARDLY) {
            System.out.println(getName() + " колеблется");
        } else if (getCourage() == CourageLevel.AVERAGE) {
            System.out.println(getName() + " планирует побег");
        } else {
            System.out.println(getName() + " готов к мятежу");
        }
    }

    // метод сбежать
    public void escape() {
        if (!isAlive() || hasEscaped) return;

        hasEscaped = true;
        System.out.println(getName() + " сбегает!");
    }

    // геттер для статуса побега
    public boolean hasEscaped() {
        return hasEscaped;
    }

    @Override
    public String toString() {
        String escapeStatus = hasEscaped ? "сбежал" : "на месте";
        return super.toString() + " [" + escapeStatus + "]";
    }
}