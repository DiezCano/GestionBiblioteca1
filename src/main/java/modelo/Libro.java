package modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
@Setter
public abstract class Libro {

    protected int isbn;
    protected String Titulo;
    protected String autor;
    protected double precioCatalo;
    protected Boolean disponible;

    public void disponible(Libro l) {

    }
}
