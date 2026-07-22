public class Alumno implements Comparable<Alumno> {

    private int matricula;
    private String nombre;

    public Alumno(int matricula, String nombre) {
        this.matricula = matricula;
        this.nombre = nombre;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (!(obj instanceof Alumno))
            return false;

        Alumno otro = (Alumno) obj;

        return this.matricula == otro.matricula;
    }

    @Override
    public int compareTo(Alumno otro) {
        return this.matricula - otro.matricula;
    }

    @Override
    public String toString() {
        return matricula + " - " + nombre;
    }
}