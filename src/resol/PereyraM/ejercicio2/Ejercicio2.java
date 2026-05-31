package resol.PereyraM.ejercicio2;

public class Ejercicio2 {
    public static void ejecutar() {
        Auto auto = new Auto("Toyota", 8000, 4);
        Moto moto = new Moto("Honda", 2500, 150);

        mostrarServicio(auto);
        mostrarServicio(moto);
    }

    public static void mostrarServicio(Vehiculo vehiculo) {
        int faltan = vehiculo.proximoServicio() - vehiculo.getKilometraje();

        System.out.println("\nVehículo: " + vehiculo.getMarca());
        System.out.println("Kilometraje actual: " + vehiculo.getKilometraje());
        System.out.println("Faltan " + faltan + " km para el service.");

        vehiculo.recorrer(faltan);

        System.out.println("Kilometraje luego de recorrer: " + vehiculo.getKilometraje());

        if (vehiculo.getKilometraje() == vehiculo.proximoServicio()) {
            vehiculo.realizarRevision();
        }
    }
}