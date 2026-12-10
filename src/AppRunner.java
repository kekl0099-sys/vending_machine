
import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private final Scanner scanner = new Scanner(System.in);

    private final MoneyAcceptor moneyAcceptor;

    private boolean isExit = false;

    private AppRunner() {

        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });

        // Выбор денежноприёмника
        moneyAcceptor = new CardAcceptor(scanner);

        // Для использования монетоприёмника:
        // moneyAcceptor = new CoinAcceptor(100);
    }

    public static void run() {
        AppRunner app = new AppRunner();

        while (!app.isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {

        print("В торговом автомате доступны:");

        showProducts(products);

        print(moneyAcceptor.getInfo());

        chooseAction(products);
    }

    private void chooseAction(UniversalArray<Product> products) {

        showActions(products);

        print(" H - Выйти");

        System.out.print("Выберите товар: ");

        String action = scanner.nextLine().trim();

        if (action.equalsIgnoreCase("h")) {
            isExit = true;
            print("Работа автомата завершена.");
            return;
        }

        Product selectedProduct = null;

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getActionLetter()
                    .getValue().equalsIgnoreCase(action)) {

                selectedProduct = products.get(i);
                break;
            }
        }

        if (selectedProduct == null) {
            print("Недопустимая буква. Попробуйте еще раз.");
            return;
        }

        boolean paymentSuccessful =
                moneyAcceptor.acceptPayment(selectedProduct.getPrice());

        if (paymentSuccessful) {
            print("Вы купили " + selectedProduct.getName());
        } else {
            print("Покупка не состоялась.");
        }
    }

    private void showActions(UniversalArray<Product> products) {

        print("Выберите товар:");

        for (int i = 0; i < products.size(); i++) {

            print(String.format(
                    " %s - %s",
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
