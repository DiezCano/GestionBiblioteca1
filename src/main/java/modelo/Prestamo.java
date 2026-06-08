package modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Prestamo {

    private Socio socio;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(int id, Socio socio, Libro libro, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {

    }

    public boolean estaActivo() {
        return Boolean.parseBoolean(null);
    }
}
