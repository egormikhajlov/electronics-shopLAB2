package by.gstu.project.cli;

import by.gstu.project.core.Product;
import by.gstu.project.core.Manufacturer;
import by.gstu.project.core.Order;

import org.fusesource.jansi.AnsiConsole;
import static org.fusesource.jansi.Ansi.ansi;
import static org.fusesource.jansi.Ansi.Color.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Включаем поддержку ANSI-цветов в консоли (важно для Windows)
        AnsiConsole.systemInstall();

        // Инициализация данных
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Phone", 500.0, 1));
        products.add(new Product(2, "Laptop", 1000.0, 1));
        products.add(new Product(3, "TV", 800.0, 2));

        List<Manufacturer> manufacturers = new ArrayList<>();
        manufacturers.add(new Manufacturer(1, "Samsung"));
        manufacturers.add(new Manufacturer(2, "LG"));

        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, 1, 2, 1000.0));
        orders.add(new Order(2, 2, 1, 1000.0));
        orders.add(new Order(3, 3, 1, 800.0));

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println(ansi().fg(GREEN).a("\nМагазин электроники (Gradle, многомодульный)").reset());
            System.out.println("1. Поиск товаров по производителю");
            System.out.println("2. Фильтрация заказов по сумме");
            System.out.println("3. Выход");
            System.out.print("Выберите действие: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Введите ID производителя (1 - Samsung, 2 - LG): ");
                int manufacturerId = scanner.nextInt();
                System.out.println(ansi().fg(CYAN).a("Товары от производителя:").reset());
                for (Product p : products) {
                    if (p.getManufacturerId() == manufacturerId) {
                        System.out.println(p.getName() + " - $" + p.getPrice());
                    }
                }
            } else if (choice == 2) {
                System.out.print("Введите минимальную сумму заказа: ");
                double minAmount = scanner.nextDouble();
                System.out.println(ansi().fg(YELLOW).a("Заказы дороже $" + minAmount + ":").reset());
                for (Order o : orders) {
                    if (o.getTotalAmount() > minAmount) {
                        System.out.println("Заказ #" + o.getId() + ": $" + o.getTotalAmount());
                    }
                }
            } else if (choice == 3) {
                break;
            }
        }
        scanner.close();
        AnsiConsole.systemUninstall(); // Освобождаем ресурсы
    }
}