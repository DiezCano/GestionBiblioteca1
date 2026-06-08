package io;

import Servicio.GestionBiblioteca;
import modelo.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CargarDatos {

    public static GestionBiblioteca cargarDesdeCSV() {

        GestionBiblioteca gestion = new GestionBiblioteca();

        Map<Integer, Libro> libros = new HashMap<>();
        Map<Integer, Socio> socios = new HashMap<>();

        try {

            // CARGAR SOCIOS
            BufferedReader brSocios =
                    new BufferedReader(new FileReader("resources/socios.csv"));

            String linea = brSocios.readLine();

            while ((linea = brSocios.readLine()) != null) {

                String[] datos = linea.split(",");

                int numero = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String email = datos[2];
                String telefono = datos[3];

                Socio socio =
                        new Socio(numero, nombre, email, telefono);

                socios.put(numero, socio);
                gestion.addSocio(socio);
            }

            brSocios.close();

            // CARGAR LIBROS
            BufferedReader brLibros =
                    new BufferedReader(new FileReader("resourrces/libros.csv"));

            linea = brLibros.readLine();

            while ((linea = brLibros.readLine()) != null) {

                String[] datos = linea.split(",");

                int isbn = Integer.parseInt(datos[0]);
                String titulo = datos[1];
                String autor = datos[2];
                double precio = Double.parseDouble(datos[3]);
                boolean disponible = Boolean.parseBoolean(datos[4]);

                String tipo = datos[5];
                String extra = datos[6];

                Libro libro;

                if (tipo.equalsIgnoreCase("Fisico")) {

                    int paginas = Integer.parseInt(extra);

                    libro = new LibroFisico(
                            isbn,
                            titulo,
                            autor,
                            precio,
                            disponible,
                            paginas
                    );

                } else {

                    double tamanyo = Double.parseDouble(extra);

                    libro = new LibroDigital(
                            isbn,
                            titulo,
                            autor,
                            precio,
                            disponible,
                            tamanyo
                    );
                }

                libros.put(isbn, libro);
            }

            brLibros.close();

            // CARGAR PRESTAMOS
            BufferedReader brPrestamos =
                    new BufferedReader(new FileReader("resources/prestamos.csv"));

            linea = brPrestamos.readLine();

            while ((linea = brPrestamos.readLine()) != null) {

                String[] datos = linea.split(",");

                int id = Integer.parseInt(datos[0]);
                int numeroSocio = Integer.parseInt(datos[1]);
                int isbnLibro = Integer.parseInt(datos[2]);

                LocalDate fechaPrestamo =
                        LocalDate.parse(datos[3]);

                LocalDate fechaDevolucion =
                        LocalDate.parse(datos[4]);

                Socio socio = socios.get(numeroSocio);
                Libro libro = libros.get(isbnLibro);

                Prestamo prestamo =
                        new Prestamo(id,
                                socio,
                                libro,
                                fechaPrestamo,
                                fechaDevolucion
                        );

                gestion.addPrestamo(prestamo);
            }

            brPrestamos.close();

        } catch (Exception e) {

            System.out.println(
                    "Error al cargar los ficheros: "
                            + e.getMessage()
            );
        }

        return gestion;
    }
}
