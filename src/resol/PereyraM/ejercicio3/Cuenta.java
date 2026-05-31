package resol.PereyraM.ejercicio3;

public abstract class Cuenta implements Auditable {
    private double saldo;

    public Cuenta(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            registrarLog("Depósito de $" + monto);
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            registrarLog("Retiro de $" + monto);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
}