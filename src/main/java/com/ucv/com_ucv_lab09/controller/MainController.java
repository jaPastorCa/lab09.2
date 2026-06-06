
package com.ucv.com_ucv_lab09.controller;

import com.ucv.com_ucv_lab09.model.EmpleadoPermanente;
import com.ucv.com_ucv_lab09.model.EmpleadoVendedor;
import com.ucv.com_ucv_lab09.service.IEmpleadoService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainController {

    // --- Tab Empleado Vendedor ---
    @FXML private TextField txtDniVendedor;
    @FXML private TextField txtNombresVendedor;
    @FXML private TextField txtApellidosVendedor;
    @FXML private TextField txtTasaComision;
    @FXML private TextField txtMontoVendido;
    @FXML private TextArea txtAreaVendedor;

    // --- Tab Empleado Permanente ---
    @FXML private TextField txtDniPermanente;
    @FXML private TextField txtApellidosPermanente;
    @FXML private TextField txtNombresPermanente;
    @FXML private TextField txtSueldoBase;
    @FXML private ComboBox<String> cmbAfiliacion;
    @FXML private TextArea txtAreaPermanente;

    private IEmpleadoService empleadoService;

    public void setEmpleadoService(IEmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @FXML
    public void initialize() {
        cmbAfiliacion.getItems().addAll("AFP", "SNP");
        cmbAfiliacion.setValue("AFP");
    }

    @FXML
    private void onCrearEmpleadoVendedor() {
        try {
            String dni = txtDniVendedor.getText().trim();
            String nombres = txtNombresVendedor.getText().trim();
            String apellidos = txtApellidosVendedor.getText().trim();

            if (dni.isEmpty() || nombres.isEmpty() || apellidos.isEmpty()) {
                txtAreaVendedor.setText("Error: Complete todos los campos.");
                return;
            }

            double tasa = Double.parseDouble(txtTasaComision.getText().replace(",", ".").trim());
            double monto = Double.parseDouble(txtMontoVendido.getText().replace(",", ".").trim());

            if (tasa < 0 || monto < 0) {
                txtAreaVendedor.setText("Error: Tasa y monto deben ser positivos.");
                return;
            }

            EmpleadoVendedor vendedor = empleadoService.crearEmpleadoVendedor(
                    dni, apellidos, nombres, monto, tasa);
            txtAreaVendedor.setText("EMPLEADO VENDEDOR:\n" + empleadoService.obtenerInformacion(vendedor));
        } catch (NumberFormatException e) {
            txtAreaVendedor.setText("Error: Ingrese valores numéricos válidos en Tasa y Monto.");
        }
    }

    @FXML
    private void onBorrarVendedor() {
        txtDniVendedor.clear();
        txtNombresVendedor.clear();
        txtApellidosVendedor.clear();
        txtTasaComision.clear();
        txtMontoVendido.clear();
        txtAreaVendedor.clear();
    }

    @FXML
    private void onCrearEmpleadoPermanente() {
        try {
            String dni = txtDniPermanente.getText().trim();
            String apellidos = txtApellidosPermanente.getText().trim();
            String nombres = txtNombresPermanente.getText().trim();
            String afiliacion = cmbAfiliacion.getValue();

            if (dni.isEmpty() || apellidos.isEmpty() || nombres.isEmpty() || afiliacion == null) {
                txtAreaPermanente.setText("Error: Complete todos los campos.");
                return;
            }

            double sueldoBase = Double.parseDouble(txtSueldoBase.getText().replace(",", ".").trim());

            if (sueldoBase < 0) {
                txtAreaPermanente.setText("Error: El sueldo base debe ser positivo.");
                return;
            }

            EmpleadoPermanente permanente = empleadoService.crearEmpleadoPermanente(
                    dni, apellidos, nombres, sueldoBase, afiliacion);
            txtAreaPermanente.setText("EMPLEADO PERMANENTE:\n" + empleadoService.obtenerInformacion(permanente));
        } catch (NumberFormatException e) {
            txtAreaPermanente.setText("Error: Ingrese un sueldo base numérico válido.");
        }
    }

    @FXML
    private void onBorrarPermanente() {
        txtDniPermanente.clear();
        txtApellidosPermanente.clear();
        txtNombresPermanente.clear();
        txtSueldoBase.clear();
        cmbAfiliacion.setValue("AFP");
        txtAreaPermanente.clear();
    }

    @FXML
    private void onSalir() {
        Platform.exit();
    }
}
