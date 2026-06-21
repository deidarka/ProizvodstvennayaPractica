package com.example.pgs3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ProductDetailController {

    @FXML
    private ImageView detailImage;

    @FXML
    private Label detailName;

    @FXML
    private Label detailDescription;

    @FXML
    private Label detailPrice;

    @FXML
    private Label detailArticle;

    @FXML
    private Label detailManufacturer;

    @FXML
    private Label detailStock;

    private MainController mainController;

    public void setMainController(MainController controller) {
        this.mainController = controller;
    }

    public void setProduct(Product product) {
        if (product != null) {
            detailName.setText(product.getName());
            detailDescription.setText(product.getDescription());
            detailPrice.setText(String.format("%,.0f ₽", product.getPrice()));

            // Загружаем картинку
            try {
                String imagePath = product.getImagePath();
                Image image = new Image(getClass().getResourceAsStream(imagePath));
                if (image != null) {
                    detailImage.setImage(image);
                } else {
                    detailImage.setStyle("-fx-background-color: #f0f0f0;");
                }
            } catch (Exception e) {
                detailImage.setStyle("-fx-background-color: #f0f0f0;");
            }

            if (product.getArticle() != null && !product.getArticle().isEmpty()) {
                detailArticle.setText(product.getArticle());
            } else {
                detailArticle.setText("ГАЗ-" + String.format("%03d", product.getId()));
            }

            if (product.getManufacturer() != null && !product.getManufacturer().isEmpty()) {
                detailManufacturer.setText(product.getManufacturer());
            } else {
                detailManufacturer.setText("ООО ПромГазСервис");
            }

            int stock = product.getStockQuantity();
            if (stock > 0) {
                detailStock.setText("В наличии: " + stock + " шт.");
                detailStock.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            } else {
                detailStock.setText("Нет в наличии");
                detailStock.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            }
        }
    }

    @FXML
    private void handleBack() {
        if (mainController != null) {
            mainController.returnToMain();
        }
    }
}