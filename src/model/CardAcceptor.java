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

        System.out.print("Введите одноразовый пароль: ");
        String password = scanner.nextLine();

        if (!password.matches("\\d{6}")) {
            System.out.println("Неверный одноразовый пароль!");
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
