package com.example.pgs3;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RegisterController {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private Label messageLabel;

    private Stage registerStage;
    private Stage mainStage;
    private boolean fromMain = false;

    public void setRegisterStage(Stage stage) {
        this.registerStage = stage;
    }

    public void setMainStage(Stage stage) {
        this.mainStage = stage;
    }

    public void setFromMain(boolean fromMain) {
        this.fromMain = fromMain;
    }

    @FXML
    private void handleRegister() {
        String login = loginField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        if (login.isEmpty() || password.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            messageLabel.setText("Заполните все поля!");
            messageLabel.setVisible(true);
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Проверка существования пользователя
        if (UserDAO.userExists(login, email)) {
            messageLabel.setText("Пользователь с таким логином или email уже существует!");
            messageLabel.setVisible(true);
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Регистрация в БД
        boolean registered = UserDAO.registerUser(login, password, email, phone);

        if (registered) {
            messageLabel.setText("Регистрация успешна!");
            messageLabel.setVisible(true);
            messageLabel.setStyle("-fx-text-fill: #C41E24;");

            // Очищаем поля
            loginField.clear();
            passwordField.clear();
            emailField.clear();
            phoneField.clear();
        } else {
            messageLabel.setText("Ошибка регистрации! Попробуйте позже.");
            messageLabel.setVisible(true);
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleBack() {
        if (registerStage != null) {
            if (fromMain) {
                registerStage.close();
            } else {
                registerStage.close();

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
                    loginStage.initOwner(mainStage);
                    loginStage.centerOnScreen();

                    LoginController controller = loader.getController();
                    controller.setLoginStage(loginStage);
                    controller.setMainStage(mainStage);
                    controller.setFromMain(true);

                    loginStage.showAndWait();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}