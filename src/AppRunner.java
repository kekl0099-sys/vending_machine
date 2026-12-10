import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private final Scanner scanner = new Scanner(System.in);

    private MoneyAcceptor moneyAcceptor;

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

        moneyAcceptor = new CoinAcceptor(scanner);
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

        print(moneyAcceptor.getInfo());

        print("Выберите действие:");
        print("1 - Купить товар");
        print("2 - Заменить денежный приёмник");
        print("h - Выйти");

        String action = scanner.nextLine();

        switch (action.toLowerCase()) {
            case "1":
                chooseProduct();
                break;
            case "2":
                changeMoneyAcceptor();
                break;
            case "h":
                isExit = true;
                break;
            default:
                print("Неверная команда!");
        }
    }

    private void chooseProduct() {
        showActions(products);

        print("Введите букву товара:");

        String action = scanner.nextLine();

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
            print("Недопустимая буква!");
            return;
        }

        if (selectedProduct == null) {
            print("Такого товара нет!");
            return;
        }

        if (moneyAcceptor.acceptPayment(selectedProduct.getPrice())) {
            print("Вы купили " + selectedProduct.getName());
        } else {
            print("Покупка отменена.");
        }
    }

    private void changeMoneyAcceptor() {
        print("Выберите новый денежный приёмник:");
        print("1 - Монетоприёмник");
        print("2 - Карточный приёмник");
        print("3 - Приёмник наличных");

        String choice = scanner.nextLine();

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
                print("Неверный выбор!");
                return;
        }

        print("Денежный приёмник успешно заменён!");
        print(moneyAcceptor.getInfo());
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