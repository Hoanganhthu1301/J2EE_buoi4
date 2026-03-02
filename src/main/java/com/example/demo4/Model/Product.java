package com.example.demo4.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Product {

    private int id;

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @Min(value = 0, message = "Giá phải >= 1 <= 99999999")
    private double price;

    @NotBlank(message = "Danh mục không được để trống")
    private String category;

    private String image;

    public Product() {}

    public Product(int id, String name, double price, String category, String image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.image = image;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}