import java.util.*;
import java.util.stream.*;

class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product{id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price + '}';
    }
}

public class ProductInventoryManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Product> inventory = new HashMap<>();

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить продукт");
            System.out.println("2. Обновить продукт");
            System.out.println("3. Удалить продукт");
            System.out.println("4. Показать все продукты");
            System.out.println("5. Фильтр по цене");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Название: ");
                    String name = sc.nextLine();
                    System.out.print("Цена: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    inventory.putIfAbsent(id, new Product(id, name, price));
                    System.out.println("Добавлено (если такого ID не было).");
                    break;
                case 2:
                    System.out.print("ID продукта для обновления: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Новое название: ");
                    String newName = sc.nextLine();
                    System.out.print("Новая цена: ");
                    double newPrice = sc.nextDouble();
                    sc.nextLine();

                    inventory.computeIfPresent(uid, (k, p) -> {
                        p.setName(newName);
                        p.setPrice(newPrice);
                        return p;
                    });
                    System.out.println("Обновлено (если ID существовал).");
                    break;
                case 3:
                    System.out.print("ID продукта для удаления: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    inventory.remove(rid);
                    System.out.println("Удалено (если было).");
                    break;
                case 4:
                    System.out.println("Все продукты:");
                    for (Product p : inventory.values()) {
                        System.out.println(p);
                    }
                    break;
                case 5:
                    System.out.print("Минимальная цена: ");
                    double minPrice = sc.nextDouble();
                    sc.nextLine();

                    inventory.values().stream()
                            .filter(p -> p.getPrice() > minPrice)
                            .forEach(System.out::println);
                    break;
                default:
                    System.out.println("Нормально введи, епта.");
            }
        }

        System.out.println("Пока.");
    }
}
