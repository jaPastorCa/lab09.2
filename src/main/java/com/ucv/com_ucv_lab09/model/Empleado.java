package com.ucv.com_ucv_lab09.model;

public abstract class Empleado {
    protected String dni;
    protected String apellidos;
    protected String nombres;

    public Empleado(String dni, String apellidos, String nombres) {
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
    }

    // Métodos abstractos según guía【079356079458685493465†L12-L13】
    public abstract double calcularIngresos();
    public abstract double calcularBonificacion();
    public abstract double calcularDescuento();

    // Método no abstracto para sueldo【079356079458685493465†L13-L14】
    public double calcularSueldoNeto() {
        return calcularIngresos() + calcularBonificacion() - calcularDescuento();
    }

    // Método no abstracto para mostrar info
    public String mostrarInformacion() {
        return String.format("""
                DNI : %s
                Apellidos : %s
                Nombres : %s
                Ingresos : S/ %.2f
                Bonificación: S/ %.2f
                Descuento : S/ %.2f
                Sueldo Neto: S/ %.2f
                """, dni, apellidos, nombres, calcularIngresos(),
                calcularBonificacion(), calcularDescuento(), calcularSueldoNeto());
    }

    // Getters y Setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
}
