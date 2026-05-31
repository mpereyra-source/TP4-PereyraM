package resol.PereyraM.ejercicio4;

public class Administrativo extends Empleado {
    private boolean remoto;

    public Administrativo(String nombre, String dni, double sueldoBase, int antiguedad, boolean remoto) {
        super(nombre, dni, sueldoBase, antiguedad);
        this.remoto = remoto;
    }

    @Override
    public double calcularSalario() {
        double descuento = remoto ? 0.12 : 0.08;
        double sueldoNeto = getSueldoBase() - (getSueldoBase() * descuento);
        return aplicarBonificacion(sueldoNeto);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nAdministrativo");
        System.out.println("Nombre: " + getNombre());
        System.out.println("DNI: " + getDni());
        System.out.println("Sueldo base: $" + getSueldoBase());
        System.out.println("Antigüedad: " + getAntiguedad() + " años");
        System.out.println("Modalidad: " + (remoto ? "Remoto" : "Presencial"));
        System.out.println("Salario neto: $" + calcularSalario());
    }
}