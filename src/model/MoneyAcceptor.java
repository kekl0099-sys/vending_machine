package model;

public interface MoneyAcceptor {
    boolean acceptPayment(int price);

    String getInfo();
}