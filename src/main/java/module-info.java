module com.example.sdt202hw9 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sdt202hw9 to javafx.fxml;
    exports com.example.sdt202hw9;
}