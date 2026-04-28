import java.util.List;

public class Maestro extends Carta implements Efecto {
    private Efecto efecto;

    public Maestro(String nombre, int numero, Efecto efecto) {
        super(nombre, "Maestro", numero);
        this.efecto = efecto;
    }

    @Override
    public void activar(List<Carta> senda) {
        if (efecto != null) efecto.activar(senda);
    }
}
