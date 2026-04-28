public class Carta {
    public String nombre;
    public String tipo;
    public int numero; // valor/numero de la carta (1..14)

    public Carta(String nombre, String tipo, int numero) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.numero = numero;
    }

    public String toString() {
        return nombre + " (" + tipo + (numero > 0 ? " #" + numero : "") + ")";
    }
}
