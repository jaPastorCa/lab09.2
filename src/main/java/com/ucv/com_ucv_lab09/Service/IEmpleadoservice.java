package com.ucv.com_ucv_lab09.Service;


import com.ucv.com_ucv_lab09.model.Empleado;
import com.ucv.com_ucv_lab09.model.EmpleadoPermanente;
import com.ucv.com_ucv_lab09.model.EmpleadoVendedor;

public interface IEmpleadoservice {
    EmpleadoVendedor crearEmpleadoVendedor(String dni, String apellidos, String nombres,
                                           double montoVendido, double tasaComision);
    EmpleadoPermanente crearEmpleadoPermanente(String dni, String apellidos, String nombres,
                                               double sueldoBase, String afiliacion);
    String obtenerInformacion(Empleado empleado);
}
