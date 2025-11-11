package com.example.vacations.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

@Entity
@Table(name = "menu_items")
public class MenuItem {
    @Id
    private Long id;

    @NotBlank(message = "Название блюда обязательно")
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё\\s-]+$", message = "Только русские и латинские буквы, пробел и дефис")
    private String dishName;

    @NotBlank(message = "Категория обязательна")
    private String category;

    @NotNull(message = "Цена обязательна")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена должна быть больше 0")
    private BigDecimal price;

    public MenuItem() {}

    public MenuItem(String dishName, String category, BigDecimal price) {
        this.dishName = dishName;
        this.category = category;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
