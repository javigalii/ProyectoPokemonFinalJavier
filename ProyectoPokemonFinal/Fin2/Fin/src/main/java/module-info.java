module org.example.fin {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.fin to javafx.fxml;
    exports org.example.fin;
}