package com.example.pgs3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String URL = "jdbc:postgresql://localhost:5432/pgs3";
    private static final String USER = "postgres";
    private static final String PASSWORD = "3785";
    private static Connection connection = null;
    private static int reconnectAttempts = 0;
    private static final int MAX_RECONNECT_ATTEMPTS = 3;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                reconnectAttempts = 0;
                connection = createNewConnection();
            }
        } catch (SQLException e) {
            connection = null;
            if (reconnectAttempts < MAX_RECONNECT_ATTEMPTS) {
                reconnectAttempts++;
                System.out.println("Попытка переподключения " + reconnectAttempts + "/" + MAX_RECONNECT_ATTEMPTS);
                return getConnection(); // Рекурсивная попытка
            }
        }
        return connection;
    }

    private static Connection createNewConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Подключение к БД успешно!");
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("Драйвер PostgreSQL не найден!");
            return null;
        } catch (SQLException e) {
            System.err.println("Ошибка подключения: " + e.getMessage());
            return null;
        }
    }
}