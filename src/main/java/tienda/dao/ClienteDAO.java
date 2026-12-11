package tienda.dao;

import tienda.Cliente;
import tienda.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteDAO {

    // INSERTAR CLIENTE
    public boolean insertar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO clientes (dni, nombre, dinero) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, cliente.getDni());
            sentencia.setString(2, cliente.getNombre());
            sentencia.setDouble(3, cliente.getDinero());

            return sentencia.executeUpdate() > 0;
        }
    }

    // LISTAR CLIENTES EXISTENTES
    public ArrayList<Cliente> listar() throws SQLException {

        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT dni, nombre, dinero FROM clientes ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                    resultado.getString("nombre"),
                    resultado.getInt("dni"),
                    resultado.getDouble("dinero")
                );

                clientes.add(cliente);
            }
        }

        return clientes;
    }

    // ACTUALIZAR SALDO DEL CLIENTE
    public boolean actualizarDinero(Cliente cliente) throws SQLException {

        String sql = "UPDATE clientes SET dinero = ? WHERE dni = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setDouble(1, cliente.getDinero());
            sentencia.setInt(2, cliente.getDni());

            return sentencia.executeUpdate() > 0;
        }
    }
}
