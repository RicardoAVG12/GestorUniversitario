public class Main {

    public static void main(String[] args) {

        Alumno a1 = new Alumno(100, "Juan");
        Alumno a2 = new Alumno(200, "Maria");
        Alumno a3 = new Alumno(300, "Pedro");
        Alumno a4 = new Alumno(200, "Maria");

        Universidad universidad = new Universidad(10);

        universidad.agregarAlumno(a1);
        universidad.agregarAlumno(a2);
        universidad.agregarAlumno(a3);

        System.out.println("=== equals() ===");
        System.out.println(a2.equals(a4));

        System.out.println("\n=== compareTo() ===");
        System.out.println(a1.compareTo(a2));
        System.out.println(a2.compareTo(a4));

        System.out.println("\n=== Busqueda recursiva ===");
        int posicion = universidad.buscarAlumno(a2);

        if (posicion != -1) {
            System.out.println("Alumno encontrado en la posicion: " + posicion);
        } else {
            System.out.println("Alumno no encontrado.");
        }
    }
}