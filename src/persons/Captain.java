package persons;

import enums.CourageLevel;
import enums.Faction;
import interfaces.Leader;

public class Captain extends Person implements Leader {
    private int commandYears;
    private Boolean attackDecision; // null = не решил, true = атаковать, false = уплыть

    public Captain(String name) {
        super(name, CourageLevel.BRAVE, Faction.LOYAL);
        this.commandYears = 10;
        this.attackDecision = null; // ещё не решил
    }

    @Override
    public void makeDecision() {
        if (attackDecision != null) {
            System.out.println(getName() + " уже принял решение");
            return;
        }

        // Простая логика
        double chance;
        if (getCourage() == CourageLevel.BRAVE) {
            chance = 0.7; // Храбрый чаще соглашается
        } else {
            chance = 0.4; // Остальные реже
        }

        attackDecision = Math.random() < chance;

        if (attackDecision) {
            System.out.println(getName() + " принимает решение: 'Согласен! Атакуем!'");
        } else {
            System.out.println(getName() + " принимает решение: 'Не хочу проливать кровь. Уплываем.'");
        }
    }

    // Геттер для решения
    public Boolean wantsToAttack() {
        return attackDecision;
    }

    public void manageShip() {
        if (!isAlive()) return;
        System.out.println(getName() + " управляет кораблём");
    }

    @Override
    public void giveOrder(String order) {
        if (!isAlive()) return;
        System.out.println(getName() + " командует: \"" + order + "\"");
    }

    @Override
    public boolean hasAuthority() {
        return isAlive() && getFaction() == Faction.LOYAL;
    }

    public int getCommandYears() {
        return commandYears;
    }

    @Override
    public String toString() {
        String decisionStatus = (attackDecision == null) ? "не решил" :
                (attackDecision ? "атаковать" : "уплыть");
        return super.toString() + " [стаж: " + commandYears + " лет, решение: " + decisionStatus + "]";
    }
}