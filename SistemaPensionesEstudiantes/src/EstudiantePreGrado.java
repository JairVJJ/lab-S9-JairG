package src;

/**
 * Subclase que representa a un estudiante de Pregrado.
 */
public class EstudiantePreGrado extends Estudiante {
    private static final long serialVersionUID = 1L;
    
    // Atributo estático para autogenerar códigos correlativos
    private static int contadorPre = 0;

    private char categoria; // 'A' o 'B'
    private double promedioPonderado;
    private String colegioProcedencia; // "Estatal" o "Particular"

    // Constructor
    public EstudiantePreGrado(String apellidos, String nombres, int semestreIngreso, 
                               char categoria, double promedioPonderado, String colegioProcedencia) {
        super(apellidos, nombres, semestreIngreso);
        this.categoria = Character.toUpperCase(categoria);
        this.promedioPonderado = promedioPonderado;
        this.colegioProcedencia = colegioProcedencia;
        
        // Autogeneración del código: EPRE0001, EPRE0002...
        contadorPre++;
        this.codigo = String.format("EPRE%04d", contadorPre);
    }

    @Override
    public double pagoParcialPension() {
        if (categoria == 'A') {
            return colegioProcedencia.equalsIgnoreCase("Particular") ? 450.0 : 320.0;
        } else if (categoria == 'B') {
            return colegioProcedencia.equalsIgnoreCase("Particular") ? 420.0 : 300.0;
        }
        return 0.0;
    }

    @Override
    public double descuentos() {
        // Mayor a 13 recibe 8% de descuento sobre el pago parcial, menor a 13 recibe 0%
        if (promedioPonderado > 13.0) {
            return pagoParcialPension() * 0.08;
        }
        return 0.0;
    }

    // Métodos recargados/adicionales para mostrar información específica
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Modalidad: Pregrado");
        System.out.println("Categoría: " + categoria);
        System.out.println("Colegio: " + colegioProcedencia);
        System.out.println("Promedio Ponderado: " + promedioPonderado);
    }

    // Getters y Setters específicos
    public char getCategoria() { return categoria; }
    public void setCategoria(char categoria) { this.categoria = categoria; }

    public double getPromedioPonderado() { return promedioPonderado; }
    public void setPromedioPonderado(double promedioPonderado) { this.promedioPonderado = promedioPonderado; }

    public String getColegioProcedencia() { return colegioProcedencia; }
    public void setColegioProcedencia(String colegioProcedencia) { this.colegioProcedencia = colegioProcedencia; }
}
