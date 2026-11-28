module com.juan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.juan to javafx.fxml;
    exports com.juan;
}
