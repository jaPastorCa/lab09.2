package com.ucv.com_ucv_lab09.model;

public class EmpleadoPermanente extends Empleado {
    private double sueldoBase;
    private String afiliacion; // AFP o SNP

    public EmpleadoPermanente(String dni, String apellidos, String nombres,
                              double sueldoBase, String afiliacion) {
        super(dni, apellidos, nombres);
        this.sueldoBase = sueldoBase;
        this.afiliacion = afiliacion;
    }

    @Override
    public double calcularIngresos() { //【079356079458685493465†L26-L27】
        return sueldoBase;
    }

    @Override
    public double calcularBonificacion() { //【079356079458685493465†L30-L31】
        return 0;
    }

    @Override
    public double calcularDescuento() { //【079356079458685493465†L28-L29】
        return "AFP".equalsIgnoreCase(afiliacion)? sueldoBase * 0.15 : sueldoBase * 0.11;
    }

    public double calcularMovilidad() { //【079356079458685493465†L34-L35】
        return calcularIngresos() < 1000? 50 : 40;
    }

    @Override
    public double calcularSueldoNeto() {
        return calcularIngresos() - calcularDescuento() + calcularMovilidad();
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + String.format("Movilidad : S/ %.2f\n", calcularMovilidad());
    }

    // Getters y Setters
    public double getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(double sueldoBase) { this.sueldoBase = sueldoBase; }
    public String getAfiliacion() { return afiliacion; }
    public void setAfiliacion(String afiliacion) { this.afiliacion = afiliacion; }
}
