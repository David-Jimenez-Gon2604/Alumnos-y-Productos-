class Alumno {

    // Atributos
    String matricula;
    String nombre;
    String carrera;
    double promedio;

    // Constructor
    public Alumno(String matricula, String nombre, String carrera, double promedio) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // Mostrar ficha
    public void mostrarFicha() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }

    // Aprobado o Reprobado
    public boolean estaAprobado() {
        return promedio >= 6;
    }

    // Main
    public static void main(String[] args) {

        // Crear objetos
        Alumno a1 = new Alumno("20253rd001", "David Jimenez", "Redes Digitales", 8.5);
        Alumno a2 = new Alumno("20246cn002", "Ana López", "Contabilidad", 5.4);

        // Mostrar ficha y estado
        System.out.println(" ALUMNO 1 ");
        a1.mostrarFicha();

        if (a1.estaAprobado()) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }

        System.out.println(" ALUMNO 2 ");
        a2.mostrarFicha();

        if (a2.estaAprobado()) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
}