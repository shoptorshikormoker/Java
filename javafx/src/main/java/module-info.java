module com.seu.javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.seu.javafx to javafx.fxml;
    exports com.seu.javafx;
}