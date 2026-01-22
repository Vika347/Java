package interfaces;

public interface Combatant { // участвовать в сражении
    void attack(); // аттаковать
    void defend(); // защищаться
    boolean canFight();
}