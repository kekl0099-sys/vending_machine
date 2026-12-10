package model;

import java.util.Scanner;

public class CoinAcceptor implements MoneyAcceptor {

    private final Scanner scanner;

    public CoinAcceptor(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public boolean acceptPayment(int price) {
        System.out.println("Стоимость товара: " + price);
        System.out.print("Внесите сумму монетами: ");

        try {
            int amount = Integer.parseInt(scanner.nextLine());

            if (amount < price) {
                System.out.println("Недостаточно монет!");
                return false;
            }

            System.out.println("Оплата прошла успешно.");
            System.out.println("Сдача: " + (amount - price));

            return true;

        } catch (NumberFormatException e) {
            System.out.println("Некорректная сумма!");
            return false;
        }
    }

    @Override
    public String getInfo() {
        return "Способ оплаты: монеты";
    }
}
