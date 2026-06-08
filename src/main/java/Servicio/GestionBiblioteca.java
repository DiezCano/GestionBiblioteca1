package Servicio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import modelo.LibroDigital;
import modelo.Prestamo;
import modelo.Socio;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class GestionBiblioteca {

    private List<Socio> socios;
    private List<Prestamo> prestamos;

    public GestionBiblioteca() {
        List<Socio> socios;
        List<Prestamo> prestamos;
    }

    //1. void addSocio(Socio s)
    public void addSocio(Socio s) {
        socios.add(s);
    }
    //2. void addPrestamo(Prestamo p)
    public void addPrestamo(Prestamo p) {
        prestamos.add(p);
    }
    //3. void removeSocio(int numeroSocio)
    public void removeSocio(int numeroSocio) {
        socios.removeIf(s -> s.getNumeroSocio() == numeroSocio);
    }
    //4. void removePrestamo(int id)

    //5. Optional<Socio> findSocioByNumero(int numero)
    // Devuelve el socio con ese número
    public Optional<Socio> findSocioByNumero(int numero) {
        return socios.stream()
                .filter(s -> s.getNumeroSocio() == numero)
                .findFirst();
    }
    //6. List<Prestamo> getPrestamosPorSocio(int numero)
    // Devuelve todos los préstamos de un socio
    public List<Prestamo> getPrestamosPorSocio(int numero) {
        return prestamos.stream()
                .filter(p -> p.getSocio().getNumeroSocio() == numero)
                .toList();
    }
    //7. List<Prestamo> getPrestamosActivos()
    // Devuelve los préstamos cuya fechaDevolucion >= hoy
    public List<Prestamo> getPrestamosActivos() {
        return prestamos.stream()
                .filter(prestamo -> prestamo.getFechaPrestamo().isEqual((ChronoLocalDate) prestamo))
                .toList();
    }
    //8. List<Prestamo> getPrestamosEnRango(LocalDate desde, LocalDate hasta)
    // Devuelve los préstamos cuya fechaPrestamo esté entre desde y hasta (inclusive)
    public List<Prestamo> getPrestamosEnRango(LocalDate desde, LocalDate hasta) {
        return prestamos.stream()
                .filter(p -> !p.getFechaPrestamo().isBefore(desde)
                        && !p.getFechaPrestamo().isAfter(hasta))
                .toList();
    }

    //9. Map<Socio, Double> getMultaTotalPorSocio()
    // Devuelve la suma de multas de cada socio

    //10. List<Socio> getSociosConMasPrestamos()
    // Devuelve los socios ordenados de mayor a menor número de préstamos
    public List<Socio> getSociosConMasPrestamos() {
        return prestamos.stream()
                .collect(Collectors.groupingBy(
                        Prestamo::getSocio,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Socio, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .toList();
    }
    //11. List<Prestamo> getPrestamosLibrosDigitales()
    // Devuelve todos los préstamos cuyo libro sea un LibroDigital
    public List<Prestamo> getPrestamosLibrosDigitales() {
        return prestamos.stream()
                .filter(p -> p.getLibro() instanceof LibroDigital)
                .toList();
    }

    public Optional<Object> getPrestamoMasTardio() {
        return null;
    }
    //  ======= (Streams avanzados) ==========

    //1. Map<String, List<Prestamo>> getPrestamosPorTipoLibro()
    //Agrupa los préstamos según el tipo de libro ("LibroFisico" o "LibroDigital")
    public Map<String, List<Prestamo>> getPrestamosPorTipoLibro() {
        return prestamos.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getLibro().getClass().getSimpleName()
                ));
    }
    //2. Map<Socio, Long> getNumeroPrestamosporSocio()
    //Devuelve cuántos préstamos ha realizado cada socio

    //3. Map<LocalDate, List<Prestamo>> getPrestamosAgrupadosPorFecha()
    //Agrupa los préstamos por fecha de préstamo, ordenados cronológicamente

    //4. Map<Socio, Double> getMultaMediaPorSocio()
    //Devuelve la multa media por préstamo de cada socio (solo los que tengan multa > 0)

    //5. Optional<Prestamo> getPrestamoMasTardio()
    //Devuelve el préstamo con la fecha de devolución más tardía

}
