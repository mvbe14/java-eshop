import java.util.*;

public class Order {
    private final List<Product> products;
    private final double totalPrice;
    private String status = "Нове";

    public Order(Cart cart) {
        products = cart.getProducts();
        totalPrice = cart.getTotalPrice();
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Замовлення: " + products + "; сума: " + totalPrice + "; статус: " + status;
    }
}
