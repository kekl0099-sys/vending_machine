package model;

import java.util.Scanner;

public class CardAcceptor implements MoneyAcceptor {

    private final Scanner scanner;

    public CardAcceptor(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public boolean acceptPayment(int price) {
        System.out.println("Стоимость товара: " + price);

        System.out.print("Введите номер банковской карты: ");
        String cardNumber = scanner.nextLine();

        if (!cardNumber.matches("\\d{16}")) {
            System.out.println("Неверный номер карты!");
            return false;
        }

        System.out.print("Введите PIN-код: ");
        String pin = scanner.nextLine();

        if (!pin.matches("\\d{4}")) {
            System.out.println("Неверный PIN-код!");
            return false;
        }

        System.out.println("Карта успешно проверена.");
        System.out.println("Оплата прошла успешно.");

        return true;
    }

    @Override
    public String getInfo() {
        return "Способ оплаты: банковская карта";
    }
}

