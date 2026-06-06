module com.ucv.com_ucv_lab09 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.ucv.com_ucv_lab09 to javafx.fxml;
    exports com.ucv.com_ucv_lab09;
    exports com.ucv.com_ucv_lab09.controller;
    opens com.ucv.com_ucv_lab09.controller to javafx.fxml;
}