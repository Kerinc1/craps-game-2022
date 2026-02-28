module com.example.crapsgame2022 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crapsgame2022 to javafx.fxml;
    exports com.example.crapsgame2022;
}