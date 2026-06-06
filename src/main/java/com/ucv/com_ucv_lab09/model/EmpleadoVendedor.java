package com.ucv.com_ucv_lab09.model;

public class EmpleadoVendedor extends Empleado {
    private double montoVendido;
    private double tasaComision;

    public EmpleadoVendedor(String dni, String apellidos, String nombres,
                            double montoVendido, double tasaComision) {
        super(dni, apellidos, nombres);
        this.montoVendido = montoVendido;
        this.tasaComision = tasaComision;
    }

    @Override
    public double calcularIngresos() { //【079356079458685493465†L16-L17】
        return montoVendido * tasaComision;
    }

    @Override
    public double calcularBonificacion() { //【079356079458685493465†L18-L19】
        if (montoVendido < 1000) return 0;
        if (montoVendido <= 5000) return calcularIngresos() * 0.05;
        return calcularIngresos() * 0.10;
    }

    @Override
    public double calcularDescuento() { //【079356079458685493465†L20-L21】
        double ingresos = calcularIngresos();
        return ingresos < 1000? ingresos * 0.11 : ingresos * 0.15;
    }

    // Getters y Setters
    public double getMontoVendido() { return montoVendido; }
    public void setMontoVendido(double montoVendido) { this.montoVendido = montoVendido; }
    public double getTasaComision() { return tasaComision; }
    public void setTasaComision(double tasaComision) { this.tasaComision = tasaComision; }
}
