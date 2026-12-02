import java.util.*;

public class Main {
    public static void main(String[] args) {
        Category laptops = new Category(1, "Laptops"), phones = new Category(2, "Smartphones"), accessories = new Category(3, "Accessories");
        List<Product> catalog = List.of(new Product(1, "Acer Nitro", 40000, "RTX 4060", laptops), new Product(2, "iPhone 13", 20000, "Good phone", phones), new Product(3, "Logitech G Pro X Superlight", 5000, "Gaming mouse", accessories));
        Cart cart = new Cart();
        List<Order> history = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("1 Каталог | 2 Додати | 3 Кошик | 4 Замовити | 5 Видалити | 6 Історія | 7 Пошук | 0 Вихід");
                if (!sc.hasNextLine()) return;
                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1" -> catalog.forEach(System.out::println);
                    case "2", "5" -> {
                        System.out.println("Введіть ID товару:");
                        if (!sc.hasNextLine()) return;
                        String id = sc.nextLine();
                        Product p = catalog.stream().filter(x -> String.valueOf(x.getId()).equals(id)).findFirst().orElse(null);
                        if (p == null) System.out.println("Не знайдено");
                        else {
                            if (choice.equals("2")) cart.addProduct(p);
                            else cart.removeProduct(p);
                        }
                    }
                    case "3" -> System.out.println(cart);
                    case "4" -> {
                        if (cart.getProducts().isEmpty()) System.out.println("Кошик порожній");
                        else {
                            Order order = new Order(cart);
                            history.add(order);
                            cart.clear();
                            System.out.println(order);
                        }
                    }
                    case "6" -> history.forEach(System.out::println);
                    case "7" -> {
                        System.out.println("Назва або категорія:");
                        if (!sc.hasNextLine()) return;
                        String q = sc.nextLine().toLowerCase(Locale.ROOT);
                        catalog.stream().filter(p -> p.getName().toLowerCase(Locale.ROOT).contains(q) || p.getCategory().getName().toLowerCase(Locale.ROOT).contains(q)).forEach(System.out::println);
                    }
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Невідома опція");
                }
            }
        }
    }
}
