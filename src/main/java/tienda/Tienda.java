package tienda;
import java.util.ArrayList;


public class Tienda {

    private String nombre;
    private ArrayList<Videojuego> videojuegos;
    private ArrayList<Empleado> empleados;
    private ArrayList<Persona> personas;
    private int idTienda;
    
    public Tienda(String nombre) {
        this.nombre = nombre;
        this.videojuegos = new ArrayList<>();
        this.empleados = new ArrayList<>();
        this.personas = new ArrayList<>();
    }

    public void agregarVideojuego(Videojuego videojuego) {
        videojuegos.add(videojuego);
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public void listarVideojuegos() {
        System.out.println("Videojuegos disponibles en " + nombre + ":");

        for (Videojuego videojuego : videojuegos) {
            videojuego.imprimir();
            System.out.println("--------------------");
        }
    }

    public void listarEmpleados() {
        System.out.println("Empleados de " + nombre + ":");

        for (Empleado empleado : empleados) {
            empleado.imprimir();
            System.out.println("--------------------");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Videojuego> getVideojuegos() {
        return videojuegos;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarPersona(Persona persona) {
    personas.add(persona);
    }

    public void listarPersonas() {
    System.out.println("Personas registradas en " + nombre + ":");

    for (Persona persona : personas) {
        persona.imprimir();
        System.out.println("--------------------");
    }
    }

    public int getIdTienda() {
    return idTienda;
    }

    public void setIdTienda(int idTienda) {
        this.idTienda = idTienda;
    }
}
