package resol.PereyraM.ejercicio3;

public class Ejercicio3 {
    public static void ejecutar() {
        CajaAhorro cuenta = new CajaAhorro("Mateo Pereyra", 10000);

        System.out.println("Saldo inicial: $" + cuenta.getSaldo());

        cuenta.depositar(5000);
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        cuenta.retirar(3000);
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        cuenta.retirar(20000);
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}