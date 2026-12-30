module com.example.cataloguefromage {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cataloguefromage to javafx.fxml;
    exports com.example.cataloguefromage;
}