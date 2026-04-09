module com.seu.ums_project {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.seu.ums_project to javafx.fxml;
    exports com.seu.ums_project;
}