module com.seu.javafx_study {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.seu.javafx_study to javafx.fxml;
    opens com.seu.javafx_study.controller to javafx.fxml;
    exports com.seu.javafx_study;
}