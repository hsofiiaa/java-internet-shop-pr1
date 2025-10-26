package ua.sofia.shop;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product p) { products.add(p); }

    public void removeProduct(Product p) { products.remove(p); }

    // Повернути копію списку товарів
    public List<Product> getProducts() { return new ArrayList<>(products); }

    public void clear() { products.clear(); }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }

    // Пошук у кошику за назвою товару або категорією - додатково
    public List<Product> search(String query) {
        String q = query.toLowerCase();
        List<Product> res = new ArrayList<>();
        for (Product p : products) {
            boolean byName = p.getName().toLowerCase().contains(q);
            boolean byCat  = p.getCategory()!=null &&
                    p.getCategory().getName().toLowerCase().contains(q);
            if (byName || byCat) res.add(p);
        }
        return res;
    }

    // Красивий текстовий вивід кошика
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product p : products) sb.append(p).append("\n");
        sb.append("Загальна вартість: ").append(getTotalPrice());
        return sb.toString();
    }
}
