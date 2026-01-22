package persons;

import enums.CourageLevel;
import enums.Faction;
import exceptions.DeadCharacterException;
import interfaces.Combatant;
import java.util.Objects;

public abstract class Person implements Combatant {
    // характеристики
    private String name;
    private CourageLevel courage;
    private Faction faction;
    private boolean isAlive;

    // конструктор
    public Person(String name, CourageLevel courage, Faction faction) {
        this.name = name;
        this.courage = courage;
        this.faction = faction;
        this.isAlive = true;
    }

    // абстрактный метод
    public abstract void makeDecision();

    // метод die() - меняет состояние из живого в мёртвого
    public void die() {
        if (!isAlive) {
            throw new DeadCharacterException(name + " уже мёртв!");
        }
        isAlive = false;
        System.out.println(name + " умирает");
    }

    // метод useItem() - использовать предмет
    public void useItem(Object item) {
        if (!isAlive) return;
        System.out.println(name + " использует: " + item);
    }

    // реализация интерфейса Combatant
    @Override
    public void attack() {
        if (!isAlive) return;
        System.out.println(name + " атакует");
    }

    @Override
    public void defend() {
        if (!isAlive) return;
        System.out.println(name + " защищается");
    }

    @Override
    public boolean canFight() {
        return isAlive && getCourage() != CourageLevel.COWARDLY;
    }


    // геттеры
    public String getName() { return name; }
    public CourageLevel getCourage() { return courage; }
    public Faction getFaction() { return faction; }
    public boolean isAlive() { return isAlive; }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return Objects.equals(name, person.name) && faction == person.faction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, faction);
    }

    @Override
    public String toString() {
        return name + " [" + faction + ", " + courage + ", " + (isAlive ? "жив" : "мёртв") + "]";
    }
}