import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private final Scanner scanner = new Scanner(System.in);

    private static boolean isExit = false;

    private AppRunner() {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
    }

    public static void run() {
        AppRunner app = new AppRunner();

        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Выберите товар:");
        showActions(products);

        print("h - Выйти");

        String action = scanner.nextLine();

        if (action.equalsIgnoreCase("h")) {
            isExit = true;
            return;
        }

        Product selectedProduct = null;

        try {
            ActionLetter letter = ActionLetter.valueOf(action.toUpperCase());

            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getActionLetter().equals(letter)) {
                    selectedProduct = products.get(i);
                    break;
                }
            }

        } catch (IllegalArgumentException e) {
            print("Недопустимая буква. Попробуйте еще раз.");
            return;
        }

        if (selectedProduct == null) {
            print("Такого товара нет!");
            return;
        }

        choosePayment(selectedProduct);
    }

    private void choosePayment(Product product) {
        print("Выберите способ оплаты:");
        print("1 - Монеты");
        print("2 - Банковская карта");
        print("3 - Наличные");

        String choice = scanner.nextLine();

        MoneyAcceptor moneyAcceptor;

        switch (choice) {
            case "1":
                moneyAcceptor = new CoinAcceptor(scanner);
                break;

            case "2":
                moneyAcceptor = new CardAcceptor(scanner);
                break;

            case "3":
                moneyAcceptor = new CashAcceptor(scanner);
                break;

            default:
                print("Неверный способ оплаты!");
                return;
        }

        print(moneyAcceptor.getInfo());

        if (moneyAcceptor.acceptPayment(product.getPrice())) {
            print("Вы купили " + product.getName());
        } else {
            print("Покупка отменена.");
        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(
                    "%s - %s",
                    products.get(i).getActionLetter().getValue(),
                    products.get(i).getName()
            ));
        }
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
