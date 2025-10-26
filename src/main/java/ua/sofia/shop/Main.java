package ua.sofia.shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Простий каталог демонстраційних товарів
    private static final List<Product> CATALOG = new ArrayList<>();
    // Історія замовлень - додатково
    private static final List<Order> HISTORY = new ArrayList<>();

    public static void main(String[] args) {
        // 1) Категорії
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // 2) Товари в каталозі
        CATALOG.add(Product.builder().id(1).name("Ноутбук").price(19999.99)
                .description("Високопродуктивний ноутбук для роботи та ігор")
                .category(electronics).build());

        CATALOG.add(Product.builder().id(2).name("Смартфон").price(12999.50)
                .description("Смартфон з великим екраном та високою автономністю")
                .category(smartphones).build());

        CATALOG.add(Product.builder().id(3).name("Навушники").price(2499.00)
                .description("Бездротові навушники з шумоізоляцією")
                .category(accessories).build());

        Cart cart = new Cart();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                \nОберіть опцію:
                1 - Переглянути список товарів
                2 - Додати товар до кошика
                3 - Переглянути кошик
                4 - Видалити товар з кошика
                5 - Пошук у кошику (назва/категорія)
                6 - Зробити замовлення
                7 - Історія замовлень
                0 - Вийти""");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> printCatalog();
                case "2" -> {
                    System.out.print("ID товару для додавання: ");
                    int id = safeInt(sc);
                    Product p = findInCatalog(id);
                    if (p != null) { cart.addProduct(p); System.out.println("Додано: " + p.getName()); }
                    else System.out.println("Товар з таким ID не знайдено.");
                }
                case "3" -> System.out.println(cart);
                case "4" -> {
                    System.out.print("ID товару для видалення: ");
                    int id = safeInt(sc);
                    Product p = findInCartById(cart, id);
                    if (p != null) { cart.removeProduct(p); System.out.println("Видалено: " + p.getName()); }
                    else System.out.println("У кошику немає товару з таким ID.");
                }
                case "5" -> {
                    System.out.print("Рядок пошуку: ");
                    String q = sc.nextLine();
                    var res = cart.search(q);
                    if (res.isEmpty()) System.out.println("Нічого не знайдено.");
                    else res.forEach(System.out::println);
                }
                case "6" -> {
                    if (cart.getProducts().isEmpty()) System.out.println("Кошик порожній. Додайте товари.");
                    else {
                        Order order = new Order(cart);
                        HISTORY.add(order);       // зберігаємо історію (самостійна робота)
                        System.out.println("\nЗамовлення оформлено:");
                        System.out.println(order);
                        cart.clear();             // очищаємо кошик після оформлення
                    }
                }
                case "7" -> {
                    if (HISTORY.isEmpty()) System.out.println("Історія порожня.");
                    else {
                        System.out.println("Історія замовлень:");
                        for (Order o : HISTORY) {
                            System.out.println("------------");
                            System.out.println(o);
                        }
                    }
                }
                case "0" -> { System.out.println("Вихід..."); return; }
                default -> System.out.println("Невірна опція.");
            }
        }
    }

    private static void printCatalog() {
        System.out.println("\nКаталог:");
        for (Product p : CATALOG) System.out.println(p);
    }

    private static Product findInCatalog(int id) {
        for (Product p : CATALOG) if (p.getId() == id) return p;
        return null;
    }

    private static Product findInCartById(Cart cart, int id) {
        for (Product p : cart.getProducts()) if (p.getId() == id) return p;
        return null;
    }

    // читання числа
    private static int safeInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine();
            try { return Integer.parseInt(s.trim()); }
            catch (NumberFormatException e) { System.out.print("Введіть ціле число: "); }
        }
    }
}
