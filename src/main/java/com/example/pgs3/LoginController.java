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

public class LoginController {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private Stage loginStage;
    private Stage mainStage;
    private boolean fromMain = false;

    public void setLoginStage(Stage stage) {
        this.loginStage = stage;
    }

    public void setMainStage(Stage stage) {
        this.mainStage = stage;
    }

    public void setFromMain(boolean fromMain) {
        this.fromMain = fromMain;
    }

    @FXML
    private void handleLogin() {
        String login = loginField.getText();
        String password = passwordField.getText();

        if (login.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Заполните все поля!");
            errorLabel.setVisible(true);
            return;
        }

        // Проверка в БД
        boolean authenticated = UserDAO.authenticateUser(login, password);

        if (authenticated) {
            errorLabel.setVisible(false);
            loginStage.close();
        } else {
            errorLabel.setText("Неверный логин или пароль!");
            errorLabel.setVisible(true);
        }
    }

    @FXML
    private void handleRegister() {
        try {
            loginStage.close();

            javafx.application.Platform.runLater(() -> {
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
                    registerStage.initOwner(mainStage);
                    registerStage.centerOnScreen();

                    RegisterController controller = loader.getController();
                    controller.setRegisterStage(registerStage);
                    controller.setMainStage(mainStage);
                    controller.setFromMain(false);

                    registerStage.showAndWait();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBack() {
        if (loginStage != null) {
            loginStage.close();
        }
    }
}