package resol.PereyraM.ejercicio4;

public class Ejercicio4 {
    public static void ejecutar() {
        Administrativo admin = new Administrativo("Laura", "12345678", 500000, 8, true);
        Produccion prod = new Produccion("Carlos", "87654321", 600000, 12, "nocturno");

        admin.mostrarInformacion();
        prod.mostrarInformacion();

        System.out.println("\nTotal de empleados registrados: " + Empleado.getTotalEmpleados());
    }
}