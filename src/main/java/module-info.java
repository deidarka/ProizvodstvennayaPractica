module com.example.pgs3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;

    opens com.example.pgs3 to javafx.fxml;
    exports com.example.pgs3;
}