package resol.PereyraM.ejercicio5;

import java.time.LocalDate;

public class Ejercicio5 {
    public static void ejecutar() {
        int meses = 3;

        Cliente c1 = new ClienteGeneral(
                "Marcos",
                "11111111",
                LocalDate.of(2026, 4, 1),
                100000,
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 5)
        );

        Cliente c2 = new Jubilado(
                "Norma",
                "22222222",
                LocalDate.of(2026, 4, 1),
                100000,
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 6, 30)
        );

        Cliente c3 = new ClienteServicioPublico(
                "Raúl",
                "33333333",
                LocalDate.of(2026, 4, 1),
                100000,
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 2)
        );

        c1.mostrarInformacion(meses);
        c2.mostrarInformacion(meses);
        c3.mostrarInformacion(meses);
    }
}