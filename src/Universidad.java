public class Universidad {

    private Alumno[] alumnos;
    private int cantidad;

    public Universidad(int capacidad) {
        alumnos = new Alumno[capacidad];
        cantidad = 0;
    }

    public void agregarAlumno(Alumno alumno) {
        if (cantidad < alumnos.length) {
            alumnos[cantidad] = alumno;
            cantidad++;
        }
    }

    public int buscarAlumno(Alumno alumno) {
        return buscarRecursivo(alumno, 0);
    }

    private int buscarRecursivo(Alumno alumno, int posicion) {
        if (posicion >= cantidad) {
            return -1;
        }

        if (alumnos[posicion].equals(alumno)) {
            return posicion;
        }

        return buscarRecursivo(alumno, posicion + 1);
    }
}