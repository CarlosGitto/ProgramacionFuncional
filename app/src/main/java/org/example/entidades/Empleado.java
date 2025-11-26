
package org.example.entidades;

public class Empleado {

    private final String nombre;
    private final String departamento;
    private final double salario;
    private final int edad;

    public Empleado(String nombre, String departamento, double salario, int edad) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.salario = salario;
        this.edad = edad;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public double getSalario() {
        return salario;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Empleado [nombre=" + nombre + ", departamento=" + departamento + ", salario=" + salario + ", edad="
                + edad + "]";
    }
}
