package com.ucv.com_ucv_lab09;

import com.ucv.com_ucv_lab09.controller.MainController;
import com.ucv.com_ucv_lab09.service.IEmpleadoService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("/com/ucv/com_ucv_lab09/main-view.fxml"));

        com.ucv.com_ucv_lab09.IEmpleadoService empleadoService = new EmpleadoService();

        fxmlLoader.setControllerFactory(controllerClass -> {
            if (controllerClass == MainController.class) {
                MainController controller = new MainController();
                controller.setEmpleadoService(empleadoService);
                return controller;
            }
            try {
                return controllerClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException("No se pudo instanciar el controller: " + controllerClass, e);
            }
        });

        Scene scene = new Scene(fxmlLoader.load(), 600, 500);
        stage.setTitle("Aplicación de Herencia: Clases y Subclases");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
