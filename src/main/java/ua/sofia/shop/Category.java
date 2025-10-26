package ua.sofia.shop;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Категорія товару (Електроніка, Смартфони
@Data                // генерує геттери/сеттери/toString
@NoArgsConstructor   // порожній конструктор
@AllArgsConstructor  // конструктор зі всіма полями
public class Category {
    private int id;
    private String name;
}
