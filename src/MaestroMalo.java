import java.util.List;

public class MaestroMalo extends Carta implements Efecto {
    private Efecto efecto;

    public MaestroMalo(String nombre, int numero, Efecto efecto) {
        super(nombre, "Falso", numero);
        this.efecto = efecto;
    }

    @Override
    public void activar(List<Carta> senda) {
        efecto.activar(senda);
    }
}
