package com.example.pgs3;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private String imagePath;
    private String category;
    private String article;
    private String manufacturer;
    private int stockQuantity;

    // Конструктор 1: для создания нового товара (без ID)
    public Product(String name, String description, double price, String imagePath) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Конструктор 2: для загрузки из БД (с ID и всеми полями)
    public Product(int id, String name, String description, double price, String imagePath,
                   String category, String article, String manufacturer, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imagePath = imagePath;
        this.category = category;
        this.article = article;
        this.manufacturer = manufacturer;
        this.stockQuantity = stockQuantity;
    }

    // Конструктор 3: для тестовых данных (с ID, но без категории и т.д.)
    public Product(int id, String name, String description, double price, String imagePath) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imagePath = imagePath;
        this.category = "Общее";
        this.article = "ГАЗ-" + String.format("%03d", id);
        this.manufacturer = "ООО ПромГазСервис";
        this.stockQuantity = 10;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImagePath() {
        if (imagePath == null || imagePath.isEmpty()) {
            return "/images/" + id + ".jpg";
        }
        return imagePath;
    }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getArticle() { return article; }
    public void setArticle(String article) { this.article = article; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
}