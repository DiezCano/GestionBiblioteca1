package modelo;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
@Setter
public class Socio {

    private int numeroSocio;
    private String nombre;
    private String email;
    private String telefono;

}
