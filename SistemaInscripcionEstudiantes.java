import java.util.ArrayList;
import java.util.List;

class SistemaInscripcionEstudiantes {

    record Estudiante(String nombre, String cedula, String carrera) {}

    static class Curso {
        private final String nombreCurso;
        private final int cupoMaximo;
        private final List<Estudiante> estudiantesInscritos;

        public Curso(String nombreCurso, int cupoMaximo) {
            this.nombreCurso = nombreCurso;
            this.cupoMaximo = cupoMaximo;
            this.estudiantesInscritos = new ArrayList<>();
        }
        public boolean inscribirEstudiante(Estudiante estudiante) {
            if (estudiantesInscritos.size() < cupoMaximo) {
                estudiantesInscritos.add(estudiante);
                return true;
            }
            return false;
        }

        public String getNombreCurso() { return nombreCurso; }
        public int getCuposDisponibles() { return cupoMaximo - estudiantesInscritos.size(); }
        public List<Estudiante> getEstudiantesInscritos() { return estudiantesInscritos; }
    }

    public static void main(String[] args) {

        Curso cursoJava = new Curso("Programación en Java", 2);
        Curso cursoBD = new Curso("Bases de Datos SQL", 5);


        Estudiante est1 = new Estudiante("Marta Gonzalez", "8-111-222", "Tecnología");
        Estudiante est2 = new Estudiante("Pedro Perez", "8-333-444", "Tecnología");
        Estudiante est3 = new Estudiante("Juan Pérez", "3-555-666", "Logística");

        System.out.println("=========================================");
        System.out.println("     PROCESO DE INSCRIPCIÓN DE ALUMNOS    ");
        System.out.println("=========================================");

        intentarInscripcion(cursoJava, est1);
        intentarInscripcion(cursoJava, est2);
        intentarInscripcion(cursoJava, est3); 

        intentarInscripcion(cursoBD, est3); 

        mostrarReporteCurso(cursoJava);
        mostrarReporteCurso(cursoBD);
    }
    private static void intentarInscripcion(Curso curso, Estudiante estudiante) {
        if (curso.inscribirEstudiante(estudiante)) {
            System.out.printf("✅ ÉXITO: %s ha sido inscrito en '%s'.\n", 
                    estudiante.nombre(), curso.getNombreCurso());
        } else {
            System.out.printf("❌ ERROR: No se pudo inscribir a %s en '%s'. ¡Curso lleno!\n", 
                    estudiante.nombre(), curso.getNombreCurso());
        }
    }
    private static void mostrarReporteCurso(Curso curso) {
        System.out.println("\n-----------------------------------------");
        System.out.printf("REPORTE: %s\n", curso.getNombreCurso());
        System.out.printf("Cupos disponibles: %d\n", curso.getCuposDisponibles());
        System.out.println("Lista de alumnos asignados:");
        
        if (curso.getEstudiantesInscritos().isEmpty()) {
            System.out.println("  (No hay estudiantes inscritos aún)");
        } else {
            for (Estudiante est : curso.getEstudiantesInscritos()) {
                System.out.printf("  - %s [Cédula: %s | Carrera: %s]\n", 
                        est.nombre(), est.cedula(), est.carrera());
            }
        }
        System.out.println("-----------------------------------------");
    }
}
