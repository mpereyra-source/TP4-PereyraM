package resol.PereyraM.ejercicio1;

public class Ejercicio1 {
    public static void ejecutar() {
        Estudiante e1 = new Estudiante("Mateo", 21, 8.5);
        Estudiante e2 = new Estudiante("Ana", 20, 6);
        Estudiante e3 = new Estudiante("Luis", 22, 9);

        Estudiante[] estudiantes = {e1, e2, e3};

        for (Estudiante e : estudiantes) {
            e.mostrarRol();
            System.out.println(e.generarReporte());
            System.out.println("----------------------");
        }
    }
}