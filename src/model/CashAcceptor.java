package model;

import java.util.Scanner;

public class CashAcceptor implements MoneyAcceptor {

    private final Scanner scanner;

    public CashAcceptor(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public boolean acceptPayment(int price) {
        System.out.println("Стоимость товара: " + price);
        System.out.print("Внесите наличные: ");

        try {
            int cash = Integer.parseInt(scanner.nextLine());

            if (cash < price) {
                System.out.println("Недостаточно денег!");
                return false;
            }

            System.out.println("Оплата прошла успешно.");
            System.out.println("Ваша сдача: " + (cash - price));

            return true;

        } catch (NumberFormatException e) {
            System.out.println("Введите корректную сумму!");
            return false;
        }
    }

    @Override
    public String getInfo() {
        return "Способ оплаты: наличные";
    }
}

