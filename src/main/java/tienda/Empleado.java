
package tienda;

public class Empleado extends Persona {

    private String puesto;

    public Empleado(String nombre, int dni) {
        super(nombre, dni);
        this.puesto = "Vendedor";
    }

    public Empleado(String nombre, int dni, String puesto) {
        super(nombre, dni);
        this.puesto = puesto;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    

    @Override
    public void imprimir() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("DNI: " + getDni());
        System.out.println("Puesto: " + puesto);
    }
}
