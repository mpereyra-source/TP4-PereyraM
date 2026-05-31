package resol.PereyraM.ejercicio4;

public class Produccion extends Empleado {
    private String turno;

    public Produccion(String nombre, String dni, double sueldoBase, int antiguedad, String turno) {
        super(nombre, dni, sueldoBase, antiguedad);
        this.turno = turno;
    }

    @Override
    public double calcularSalario() {
        double descuento;

        if (turno.equalsIgnoreCase("diurno")) {
            descuento = 0.08;
        } else {
            descuento = 0.06;
        }

        double sueldoNeto = getSueldoBase() - (getSueldoBase() * descuento);
        return aplicarBonificacion(sueldoNeto);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nEmpleado de Producción");
        System.out.println("Nombre: " + getNombre());
        System.out.println("DNI: " + getDni());
        System.out.println("Sueldo base: $" + getSueldoBase());
        System.out.println("Antigüedad: " + getAntiguedad() + " años");
        System.out.println("Turno: " + turno);
        System.out.println("Salario neto: $" + calcularSalario());
    }
}