package resol.PereyraM.ejercicio5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Cliente implements PrestamoCalculable {
    private String nombre;
    private String dni;
    private LocalDate fechaPrestamo;
    private double montoSolicitado;
    private LocalDate fechaPactadaPago;
    private LocalDate fechaEfectivaPago;

    public Cliente(String nombre, String dni, LocalDate fechaPrestamo, double montoSolicitado, LocalDate fechaPactadaPago, LocalDate fechaEfectivaPago) {
        this.nombre = nombre;
        this.dni = dni;
        this.fechaPrestamo = fechaPrestamo;
        this.montoSolicitado = montoSolicitado;
        this.fechaPactadaPago = fechaPactadaPago;
        this.fechaEfectivaPago = fechaEfectivaPago;
    }

    public double getMontoSolicitado() {
        return montoSolicitado;
    }

    public LocalDate getFechaPactadaPago() {
        return fechaPactadaPago;
    }

    public LocalDate getFechaEfectivaPago() {
        return fechaEfectivaPago;
    }

    public abstract String getTipoCliente();

    public long diasAtraso() {
        if (fechaEfectivaPago.isAfter(fechaPactadaPago)) {
            return ChronoUnit.DAYS.between(fechaPactadaPago, fechaEfectivaPago);
        }
        return 0;
    }

    public double calcularPenalidad() {
        return montoSolicitado * 0.02 * diasAtraso();
    }

    public void mostrarInformacion(int meses) {
        double interes = calcularInteres(montoSolicitado, meses);
        double penalidad = calcularPenalidad();
        double total = montoSolicitado + interes + penalidad;

        System.out.println("\nCliente: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("Tipo: " + getTipoCliente());
        System.out.println("Fecha préstamo: " + fechaPrestamo);
        System.out.println("Monto solicitado: $" + montoSolicitado);
        System.out.println("Fecha pactada de pago: " + fechaPactadaPago);
        System.out.println("Fecha efectiva de pago: " + fechaEfectivaPago);
        System.out.println("Interés: $" + interes);

        if (diasAtraso() > 0) {
            System.out.println("Pagó con atraso de " + diasAtraso() + " días.");
            System.out.println("Penalidad: $" + penalidad);
        } else {
            System.out.println("Pagó en término.");
        }

        System.out.println("Monto final a pagar: $" + total);
    }
}