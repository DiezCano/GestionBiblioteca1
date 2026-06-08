package modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class LibroDigital extends Libro {

    private Double tamanyoMB;

    public LibroDigital(int isbn, String Titulo, String autor, double precioCatalo, Boolean disponible, double tamanyo) {
        super(isbn, Titulo, autor, precioCatalo, disponible);
    }

}
