package ua.sofia.shop;

import java.util.ArrayList;
import java.util.List;

// Замовлення, створене з кошика
public class Order {
    private final List<Product> products; // копія з кошика
    private final double totalPrice;      // сума
    private String status;                // "Нове", "Оплачене", "Відправлене"

    public Order(Cart cart) {
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    public List<Product> getProducts() { return new ArrayList<>(products); }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення:\n");
        for (Product p : products) sb.append(p).append("\n");
        sb.append("Загальна вартість: ").append(totalPrice).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
