package src;

import java.io.Serializable;

/**
 * Clase abstracta que representa la base jerárquica de un Estudiante.
 * Implementa Serializable para la persistencia e interfaz Constantes para el IGV.
 */
public abstract class Estudiante implements Serializable, Constantes {
    private static final long serialVersionUID = 1L;
    
    // Atributos encapsulados comunes
    protected String codigo;
    protected String apellidos;
    protected String nombres;
    protected int semestreIngreso;

    // Constructor
    public Estudiante(String apellidos, String nombres, int semestreIngreso) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.semestreIngreso = semestreIngreso;
    }

    // Métodos abstractos obligatorios
    public abstract double pagoParcialPension();
    public abstract double descuentos();

    // Método concreto común para calcular el pago final aplicando el IGV
    public double pagoFinal() {
        double parcial = pagoParcialPension();
        double descuento = descuentos();
        double subtotal = parcial - descuento;
        return subtotal + (subtotal * IGV);
    }

    // Métodos Getter y Setter
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public int getSemestreIngreso() { return semestreIngreso; }
    public void setSemestreIngreso(int semestreIngreso) { this.semestreIngreso = semestreIngreso; }

    // Método para mostrar información básica
    public void mostrarInformacion() {
        System.out.println("Código: " + codigo);
        System.out.println("Estudiante: " + apellidos + ", " + nombres);
        System.out.println("Semestre de Ingreso: " + semestreIngreso);
    }
}
