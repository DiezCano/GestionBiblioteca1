package modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class LibroFisico extends Libro {

    private int numeroPaginas;

    public LibroFisico(int isbn, String Titulo, String autor, double precioCatalo, Boolean disponible, int paginas) {
        super(isbn, Titulo, autor, precioCatalo, disponible);
    }

}
