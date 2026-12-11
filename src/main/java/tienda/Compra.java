package tienda;
import java.util.ArrayList;

public class Compra {

    private int numero;
    private ArrayList<Videojuego> videojuegos;
    private double total;

    public Compra(int numero) {
        this.numero = numero;
        this.videojuegos = new ArrayList<>();
        this.total = 0;
    }

    public void agregarVideojuego(Videojuego videojuego) {
        videojuegos.add(videojuego);
    }

    public void calcularTotal() {
        total = 0;

        for (Videojuego videojuego : videojuegos) {
            total += videojuego.getPrecio();
        }
    }

    public int getNumero() {
        return numero;
    }

    public double getTotal() {
        return total;
    }

    public ArrayList<Videojuego> getVideojuegos() {
        return videojuegos;
    }

    public void imprimir() {
        System.out.println("Número de compra: " + numero);

        System.out.println("Videojuegos:");

        for (Videojuego videojuego : videojuegos) {
            System.out.println("- " + videojuego.getNombre()
                    + " | $" + videojuego.getPrecio());
        }

        System.out.println("Total: $" + total);
    }
}