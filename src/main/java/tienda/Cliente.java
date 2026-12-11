
package tienda;

public class Cliente extends Persona {

    private double dinero;

    public Cliente(String nombre, int dni, double dinero) {
        super(nombre, dni);
        this.dinero = dinero;
    }

    public double getDinero() {
        return dinero;
    }

    public void setDinero(double dinero) {
        this.dinero = dinero;
    }

    public void gastar(double cantidad) {
        if (cantidad > 0 && dinero >= cantidad) {
            dinero -= cantidad;
        }
    }

    @Override
    public void imprimir() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("DNI: " + getDni());
        System.out.println("Dinero: " + dinero);
    }
}
