package resol.PereyraM.ejercicio1;

public class Estudiante extends Persona implements Informable {
    private String nombre;
    private int edad;
    private double notaFinal;

    public Estudiante(String nombre, int edad, double notaFinal) {
        this.nombre = nombre;
        this.edad = edad;
        setNotaFinal(notaFinal);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        if (notaFinal >= 0 && notaFinal <= 10) {
            this.notaFinal = notaFinal;
        } else {
            this.notaFinal = 0;
        }
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Alumno");
    }

    @Override
    public String generarReporte() {
        String condicion = notaFinal >= 7 ? "Promocionó" : "No promocionó";

        return "Nombre: " + nombre +
                "\nEdad: " + edad +
                "\nNota final: " + notaFinal +
                "\nCondición: " + condicion;
    }
}