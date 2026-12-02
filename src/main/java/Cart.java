import java.util.*;

public class Cart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void clear() {
        products.clear();
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }

    @Override
    public String toString() {
        return "Кошик: " + products + "\nЗагальна вартість: " + getTotalPrice();
    }
}
