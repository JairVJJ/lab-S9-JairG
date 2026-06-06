package src;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que simula el controlador y la interfaz para probar el aplicativo
 * aplicando el manejo de excepciones numéricas requerido.
 */
public class Main {
    
    // Simulación del método "Listar" polimórfico que iría acoplado a un JTextArea
    public static void listarEstudiante(Estudiante est) {
        System.out.println("\n=========================================");
        System.out.println("      REPORTE COMPLETO DE MATRÍCULA      ");
        System.out.println("=========================================");
        
        // Invocación polimórfica de métodos abstractos
        est.mostrarInformacion();
        System.out.println("-----------------------------------------");
        System.out.println("Pago Parcial Base : S/. " + est.pagoParcialPension());
        System.out.println("Descuento Aplicado: S/. " + est.descuentos());
        System.out.println("Pago Final (+IGV) : S/. " + est.pagoFinal());
        System.out.println("=========================================\n");
    }

    public static void main(String[] args) {
        List<Estudiante> listaEstudiantes = new ArrayList<>();

        System.out.println("--- REGISTRANDO ESTUDIANTES (Simulación Interfaz Gráfica) ---");

        // Caso 1: Estudiante de Pregrado con datos correctos
        try {
            // Datos simulados leídos de campos de texto
            String apellidos = "Gomez Perez";
            String nombres = "Carlos Juan";
            int semestre = Integer.parseInt("20261");
            char categoria = 'A';
            double promedio = Double.parseDouble("15.5"); // Pasará la validación numérica
            String colegio = "Particular";

            EstudiantePreGrado pre1 = new EstudiantePreGrado(apellidos, nombres, semestre, categoria, promedio, colegio);
            listaEstudiantes.add(pre1);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Error en ingreso numérico de Pregrado: " + e.getMessage());
        }

        // Caso 2: Estudiante de Pregrado con error sintáctico numérico (Tratamiento de Excepciones)
        try {
            String apellidos = "Alva Diaz";
            String nombres = "Maria";
            int semestre = Integer.parseInt("20261");
            char categoria = 'B';
            // Simulación de entrada inválida en la caja de texto del promedio ("14..5" en vez de "14.5")
            double promedio = Double.parseDouble("14..5"); 
            String colegio = "Estatal";

            EstudiantePreGrado pre2 = new EstudiantePreGrado(apellidos, nombres, semestre, categoria, promedio, colegio);
            listaEstudiantes.add(pre2);
        } catch (NumberFormatException e) {
            System.out.println("[ALERTA TRYCATCH] Se capturó un dato numérico inválido en el formulario: " + e.toString());
        }

        // Caso 3: Estudiante de Postgrado con datos correctos
        try {
            String apellidos = "Rodriguez Saavedra";
            String nombres = "Ana Lucia";
            int semestre = Integer.parseInt("20261");
            String grado = "Bachiller";

            EstudiantePostgrado pos1 = new EstudiantePostgrado(apellidos, nombres, semestre, grado);
            listaEstudiantes.add(pos1);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Error en ingreso numérico de Postgrado: " + e.getMessage());
        }

        // Caso 4: Otro estudiante de Postgrado para verificar autogeneración correlativa de código
        try {
            String apellidos = "Torres Luna";
            String nombres = "Marcos";
            int semestre = Integer.parseInt("20261");
            String grado = "Titulado";

            EstudiantePostgrado pos2 = new EstudiantePostgrado(apellidos, nombres, semestre, grado);
            listaEstudiantes.add(pos2);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Error en ingreso numérico de Postgrado: " + e.getMessage());
        }

        // Listar los objetos registrados de forma polimórfica
        System.out.println("\n--- MOSTRANDO RESULTADOS EN PANTALLA ---");
        for (Estudiante est : listaEstudiantes) {
            listarEstudiante(est);
        }
    }
}
