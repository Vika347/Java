package persons;

import enums.CourageLevel;
import enums.Faction;
import interfaces.Leader;

public class RobinsonCrusoe extends Person implements Leader {
    private int survivalDays;
    private boolean hasProposedPlan;

    public RobinsonCrusoe(String name) {
        super(name, CourageLevel.BRAVE, Faction.LOYAL);
        this.survivalDays = 0;
        this.hasProposedPlan = false;
    }

    @Override
    public void makeDecision() {
        survivalDays++;

        if (!hasProposedPlan) {
            // Первое решение - предложить план нападения
            System.out.println("\n" + getName() + " принимает решение:");
            giveOrder("Так к делу, господа!");
            giveOrder("Подкрадемся к ним, пока они спят, и дадим по ним залп!");
            distributeAmmunition();
            hasProposedPlan = true;
        } else {
            // Последующие решения - просто выживать
            System.out.println(getName() + " выживает на острове");
        }
    }

    public void distributeAmmunition() {
        if (!isAlive()) return;
        System.out.println(getName() + ": 'Прежде всего вот вам три ружья, вот порох и пули'");
    }

    // Реакция на решение капитана
    public void reactToCaptainDecision(boolean captainAgrees) {
        if (captainAgrees) {
            System.out.println(getName() + ": 'Отлично! Действуем по плану!'");
        } else {
            System.out.println(getName() + ": 'Значит, тем более необходимо принять мой совет!'");
            System.out.println(getName() + ": 'Но поступайте как знаете...'");
        }
    }

    public int getSurvivalDays() {
        return survivalDays;
    }

    @Override
    public void giveOrder(String order) {
        if (!isAlive()) return;
        System.out.println(getName() + ": \"" + order + "\"");
    }

    @Override
    public boolean hasAuthority() {
        return isAlive();
    }

    @Override
    public String toString() {
        return super.toString() + " [дней на острове: " + survivalDays + "]";
    }
}