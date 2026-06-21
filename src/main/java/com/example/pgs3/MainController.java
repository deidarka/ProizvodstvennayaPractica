package com.example.pgs3;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML
    private TilePane productGrid;

    @FXML
    private TextField searchField;

    @FXML
    private Button searchButton;

    private List<Product> allProducts = new ArrayList<>();
    private Stage primaryStage;
    private Scene mainScene;

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
        this.mainScene = stage.getScene();
    }

    @FXML
    public void initialize() {
        loadProducts();
        searchButton.setOnAction(e -> handleSearch());
        searchField.setOnAction(e -> handleSearch());
    }

    private void loadProducts() {
        try {
            if (DatabaseConfig.getConnection() != null) {
                allProducts = ProductDAO.getAllProducts();
                if (allProducts.isEmpty()) {
                    allProducts = ProductData.getProducts();
                }
            } else {
                allProducts = ProductData.getProducts();
            }
        } catch (Exception e) {
            allProducts = ProductData.getProducts();
        }
        displayProducts(allProducts);
    }

    @FXML
    private void handleSearch() {
        String query = searchField.getText().toLowerCase().trim();
        if (query.isEmpty()) {
            displayProducts(allProducts);
            return;
        }

        List<Product> filtered = new ArrayList<>();
        for (Product product : allProducts) {
            if (product.getName().toLowerCase().contains(query) ||
                    product.getDescription().toLowerCase().contains(query)) {
                filtered.add(product);
            }
        }
        displayProducts(filtered);
    }

    private void displayProducts(List<Product> products) {
        productGrid.getChildren().clear();
        try {
            for (Product product : products) {
                VBox card = createProductCard(product);
                productGrid.getChildren().add(card);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private VBox createProductCard(Product product) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("product-card.fxml"));
        VBox card = loader.load();

        loadProductImage(card, product);
        setProductLabels(card, product);
        setupDetailButton(card, product);

        return card;
    }

    private void loadProductImage(VBox card, Product product) {
        ImageView imageView = (ImageView) card.lookup("#productImage");
        if (imageView == null) return;

        try {
            Image image = new Image(getClass().getResourceAsStream(product.getImagePath()));
            imageView.setImage(image != null ? image : null);
            if (image == null) imageView.setStyle("-fx-background-color: #f0f0f0;");
        } catch (Exception e) {
            imageView.setStyle("-fx-background-color: #f0f0f0;");
        }
    }

    private void setProductLabels(VBox card, Product product) {
        Label nameLabel = (Label) card.lookup("#productName");
        Label descLabel = (Label) card.lookup("#productDesc");
        Label priceLabel = (Label) card.lookup("#productPrice");

        if (nameLabel != null) nameLabel.setText(product.getName());
        if (descLabel != null) descLabel.setText(product.getDescription());
        if (priceLabel != null) priceLabel.setText(String.format("%,.0f ₽", product.getPrice()));
    }

    private void setupDetailButton(VBox card, Product product) {
        Button detailButton = (Button) card.lookup("#detailButton");
        if (detailButton != null) {
            detailButton.setOnAction(e -> openProductDetail(product));
        }
    }

    private void openProductDetail(Product product) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("product-detail.fxml"));
            Parent root = loader.load();

            ProductDetailController controller = loader.getController();
            controller.setMainController(this);
            controller.setProduct(product);

            Scene detailScene = new Scene(root);
            primaryStage.setScene(detailScene);
            primaryStage.setMaximized(true);
            primaryStage.setTitle("Детали товара");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnToMain() {
        if (mainScene != null) {
            primaryStage.setScene(mainScene);  // <-- ВОЗВРАЩАЕМ СОХРАНЕННУЮ СЦЕНУ
            primaryStage.setMaximized(true);
            primaryStage.setTitle("ПромГазСервис - Газовое оборудование");
        } else {
            // Если mainScene не сохранилась - перезагружаем
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));
                Parent root = loader.load();

                MainController controller = loader.getController();
                controller.setPrimaryStage(primaryStage);

                Scene scene = new Scene(root);
                primaryStage.setScene(scene);
                primaryStage.setMaximized(true);
                primaryStage.setTitle("ПромГазСервис - Газовое оборудование");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login-view.fxml"));
            Parent root = loader.load();

            Stage loginStage = new Stage();
            loginStage.setTitle("Вход");
            loginStage.setScene(new Scene(root));
            loginStage.setWidth(450);
            loginStage.setHeight(550);
            loginStage.setResizable(false);
            loginStage.initModality(Modality.WINDOW_MODAL);
            loginStage.initOwner(primaryStage);
            loginStage.centerOnScreen();

            LoginController controller = loader.getController();
            controller.setLoginStage(loginStage);
            controller.setMainStage(primaryStage);
            controller.setFromMain(true);

            loginStage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("register-view.fxml"));
            Parent root = loader.load();

            Stage registerStage = new Stage();
            registerStage.setTitle("Регистрация");
            registerStage.setScene(new Scene(root));
            registerStage.setWidth(450);
            registerStage.setHeight(650);
            registerStage.setResizable(false);
            registerStage.initModality(Modality.WINDOW_MODAL);
            registerStage.initOwner(primaryStage);
            registerStage.centerOnScreen();

            RegisterController controller = loader.getController();
            controller.setRegisterStage(registerStage);
            controller.setMainStage(primaryStage);
            controller.setFromMain(true);

            registerStage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}