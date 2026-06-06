package src;

/**
 * Subclase que representa a un estudiante de Postgrado.
 */
public class EstudiantePostgrado extends Estudiante {
    private static final long serialVersionUID = 1L;
    
    // Atributo estático para autogenerar códigos correlativos
    private static int contadorPos = 0;

    private String gradoAcademico; // "Bachiller" o "Titulado"

    // Constructor
    public EstudiantePostgrado(String apellidos, String nombres, int semestreIngreso, String gradoAcademico) {
        super(apellidos, nombres, semestreIngreso);
        this.gradoAcademico = gradoAcademico;
        
        // Autogeneración del código: EPOS0001, EPOS0002...
        contadorPos++;
        this.codigo = String.format("EPOS%04d", contadorPos);
    }

    @Override
    public double pagoParcialPension() {
        if (gradoAcademico.equalsIgnoreCase("Bachiller")) {
            return 400.0;
        } else if (gradoAcademico.equalsIgnoreCase("Titulado")) {
            return 350.0;
        }
        return 0.0;
    }

    @Override
    public double descuentos() {
        // Los Estudiantes de Postgrado no gozan de descuentos
        return 0.0;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Modalidad: Postgrado");
        System.out.println("Grado Académico: " + gradoAcademico);
    }

    // Getters y Setters específicos
    public String getGradoAcademico() { return gradoAcademico; }
    public void setGradoAcademico(String gradoAcademico) { this.gradoAcademico = gradoAcademico; }
}
