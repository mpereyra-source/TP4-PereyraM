package resol.PereyraM.ejercicio3;

public class CajaAhorro extends Cuenta {
    private String titular;

    public CajaAhorro(String titular, double saldo) {
        super(saldo);
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    @Override
    public void registrarLog(String movimiento) {
        System.out.println("LOG - " + titular + ": " + movimiento);
    }
}