package Aplicacion;

import io.CargarDatos;
import modelo.Prestamo;
import modelo.Socio;
import Servicio.GestionBiblioteca;

import java.util.Map;
import java.util.Scanner;

public class BibliotecaApp {

    public static void main(String[] args) {

        GestionBiblioteca gestion = CargarDatos.cargarDesdeCSV();

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1. Mostrar socios y préstamos activos");
            System.out.println("2. Mostrar préstamos activos");
            System.out.println("3. Mostrar multa total por socio");
            System.out.println("4. Mostrar socios con más préstamos");
            System.out.println("5. Mostrar préstamos de libros digitales");
            System.out.println("6. Mostrar préstamos agrupados por tipo de libro");
            System.out.println("7. Mostrar préstamo con devolución más tardía");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:
                    for (Socio s : gestion.getSocios()) {

                        System.out.println("\n" + s);

                        gestion.getPrestamosPorSocio(s.getNumeroSocio())
                                .stream()
                                .filter(Prestamo::estaActivo)
                                .forEach(System.out::println);
                    }
                    break;

                case 2:
                    gestion.getPrestamosActivos()
                            .forEach(System.out::println);
                    break;
                case 3:

                case 4:
                    gestion.getSociosConMasPrestamos()
                            .forEach(System.out::println);
                    break;

                case 5:
                    gestion.getPrestamosLibrosDigitales()
                            .forEach(System.out::println);
                    break;

                case 6:
                    gestion.getPrestamosPorTipoLibro()
                        .forEach(System.out::printf);
                case 7:
                    gestion.getPrestamoMasTardio()
                            .ifPresent(System.out::println);
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
