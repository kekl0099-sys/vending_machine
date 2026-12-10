
package model;

public class CoinAcceptor implements MoneyAcceptor {

    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public boolean acceptPayment(int price) {
        if (amount < price) {
            System.out.println("Недостаточно монет!");
            return false;
        }

        amount -= price;

        System.out.println("Оплата монетами прошла успешно.");
        return true;
    }

    @Override
    public String getInfo() {
        return "Доступно монет: " + amount;
    }
}
