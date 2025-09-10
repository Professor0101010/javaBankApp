module org.example.javabankapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.javabankapp to javafx.fxml;
    exports org.example.javabankapp;
}