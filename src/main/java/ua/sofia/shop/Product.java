package ua.sofia.shop;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Товар інтернет-магазину
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder             // зручно створювати: Product.builder().id(...).name(...).build()
public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;
}
