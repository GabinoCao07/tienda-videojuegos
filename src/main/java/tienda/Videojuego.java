package tienda;

public class Videojuego {

    private String nombre;
    private int stock;
    private String genero;
    private double precio;
    private int idVideojuego;

    public Videojuego(String nombre, double precio, String genero, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.genero = genero;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void vender() {
        if (stock > 0) {
            stock--;
            System.out.println("Videojuego vendido correctamente.");
        } else {
            System.out.println("No hay stock disponible.");
        }
    }

    public int getIdVideojuego() {
    return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
    this.idVideojuego = idVideojuego;
    }

    public void imprimir() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Género: " + genero);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
    }
}
