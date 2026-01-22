package interfaces;

public interface Leader {
    void giveOrder(String order);           // отдать приказ
    boolean hasAuthority();                 // имеет ли авторитет
}