package tienda.dao;

import tienda.Empleado;
import tienda.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EmpleadoDAO {

    // INSERT: guardar un empleado en la base de datos
    public boolean insertar(Empleado empleado, int idTienda) throws SQLException {

        String sql = "INSERT INTO empleados (dni, nombre, puesto, id_tienda) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setInt(1, empleado.getDni());
                sentencia.setString(2, empleado.getNombre());
                sentencia.setString(3, empleado.getPuesto());
                sentencia.setInt(4, idTienda);

                return sentencia.executeUpdate() > 0;
            }
        }
    }
    // SELECT: recuperar empleados de la tienda seleccionada
    public ArrayList<Empleado> listar(int idTienda) throws SQLException {
        ArrayList<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT dni, nombre, puesto FROM empleados WHERE id_tienda = ? ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar()) {
            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }
            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                sentencia.setInt(1, idTienda);
                try (ResultSet resultado = sentencia.executeQuery()) {
                    while (resultado.next()) {
                        empleados.add(new Empleado(
                            resultado.getString("nombre"),
                            resultado.getInt("dni"),
                            resultado.getString("puesto")
                        ));
                    }
                }
            }
        }
        return empleados;
    }
}
