module com.seu.ui_ux_deshboard_project {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.seu.ui_ux_deshboard_project to javafx.fxml;
    exports com.seu.ui_ux_deshboard_project;
}