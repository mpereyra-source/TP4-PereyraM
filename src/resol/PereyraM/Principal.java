package resol.PereyraM;

import java.util.Scanner;

import resol.PereyraM.ejercicio1.Ejercicio1;
import resol.PereyraM.ejercicio2.Ejercicio2;
import resol.PereyraM.ejercicio3.Ejercicio3;
import resol.PereyraM.ejercicio4.Ejercicio4;
import resol.PereyraM.ejercicio5.Ejercicio5;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== TP4 - MENU =====");
            System.out.println("1. Gestión Académica");
            System.out.println("2. Sistema de Vehículos");
            System.out.println("3. Sistema Bancario");
            System.out.println("4. Gestión de Empleados");
            System.out.println("5. Préstamos Bancarios");
            System.out.println("0. Salir");
            System.out.print("Elegí una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Ejercicio1.ejecutar();
                    break;
                case 2:
                    Ejercicio2.ejecutar();
                    break;
                case 3:
                    Ejercicio3.ejecutar();
                    break;
                case 4:
                    Ejercicio4.ejecutar();
                    break;
                case 5:
                    Ejercicio5.ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}