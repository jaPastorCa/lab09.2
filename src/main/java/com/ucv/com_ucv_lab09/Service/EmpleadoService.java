package com.ucv.com_ucv_lab09.Service;


import com.ucv.com_ucv_lab09.model.Empleado;
import com.ucv.com_ucv_lab09.model.EmpleadoPermanente;
import com.ucv.com_ucv_lab09.model.EmpleadoVendedor;

public class EmpleadoService implements IEmpleadoservice {

    @Override
    public EmpleadoVendedor crearEmpleadoVendedor(String dni, String apellidos, String nombres,
                                                  double montoVendido, double tasaComision) {
        return new EmpleadoVendedor(dni, apellidos, nombres, montoVendido, tasaComision);
    }

    @Override
    public EmpleadoPermanente crearEmpleadoPermanente(String dni, String apellidos, String nombres,
                                                      double sueldoBase, String afiliacion) {
        return new EmpleadoPermanente(dni, apellidos, nombres, sueldoBase, afiliacion);
    }

    @Override
    public String obtenerInformacion(Empleado empleado) {
        return empleado.mostrarInformacion();
    }
}
