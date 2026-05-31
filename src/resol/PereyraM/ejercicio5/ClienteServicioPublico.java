package resol.PereyraM.ejercicio5;

import java.time.LocalDate;

public class ClienteServicioPublico extends Cliente {
    public ClienteServicioPublico(String nombre, String dni, LocalDate fechaPrestamo, double montoSolicitado, LocalDate fechaPactadaPago, LocalDate fechaEfectivaPago) {
        super(nombre, dni, fechaPrestamo, montoSolicitado, fechaPactadaPago, fechaEfectivaPago);
    }

    @Override
    public double calcularInteres(double monto, int meses) {
        return monto * 0.10 * meses;
    }

    @Override
    public String getTipoCliente() {
        return "Cliente que presta servicios públicos";
    }
}