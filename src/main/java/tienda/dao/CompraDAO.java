
package tienda.dao;

import tienda.Compra;
import tienda.Cliente;
import tienda.Empleado;
import tienda.Videojuego;
import tienda.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class CompraDAO {

    // REGISTRAR COMPRA COMPLETA
    public boolean registrar(Compra compra, Cliente cliente, Empleado empleado)
            throws SQLException {

        String sqlCompra = "INSERT INTO compras "
                + "(numero, dni_cliente, dni_empleado, total) "
                + "VALUES (?, ?, ?, ?)";

        String sqlDetalle = "INSERT INTO detalle_compra "
                + "(numero_compra, id_videojuego, cantidad, precio_unitario) "
                + "VALUES (?, ?, ?, ?)";

        String sqlDinero = "UPDATE clientes SET dinero = dinero - ? "
                + "WHERE dni = ? AND dinero >= ?";

        String sqlStock = "UPDATE videojuegos SET stock = stock - 1 "
                + "WHERE id_videojuego = ? AND stock >= 1";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            // INICIAR TRANSACCION
            conexion.setAutoCommit(false);

            try {

                // 1. REGISTRAR COMPRA
                try (PreparedStatement sentencia =
                        conexion.prepareStatement(sqlCompra)) {

                    sentencia.setInt(1, compra.getNumero());
                    sentencia.setInt(2, cliente.getDni());
                    sentencia.setInt(3, empleado.getDni());
                    sentencia.setDouble(4, compra.getTotal());

                    sentencia.executeUpdate();
                }

                // 2. REGISTRAR DETALLES
                try (PreparedStatement sentencia =
                        conexion.prepareStatement(sqlDetalle)) {

                    for (Videojuego videojuego : compra.getVideojuegos()) {

                        sentencia.setInt(1, compra.getNumero());
                        sentencia.setInt(2, videojuego.getIdVideojuego());
                        sentencia.setInt(3, 1);
                        sentencia.setDouble(4, videojuego.getPrecio());

                        sentencia.executeUpdate();
                    }
                }

                // 3. DESCONTAR DINERO DEL CLIENTE
                try (PreparedStatement sentencia =
                        conexion.prepareStatement(sqlDinero)) {

                    sentencia.setDouble(1, compra.getTotal());
                    sentencia.setInt(2, cliente.getDni());
                    sentencia.setDouble(3, compra.getTotal());

                    if (sentencia.executeUpdate() == 0) {
                        throw new SQLException(
                            "El cliente no tiene suficiente dinero o no existe."
                        );
                    }
                }

                // 4. DESCONTAR STOCK
                try (PreparedStatement sentencia =
                        conexion.prepareStatement(sqlStock)) {

                    for (Videojuego videojuego : compra.getVideojuegos()) {

                        sentencia.setInt(1, videojuego.getIdVideojuego());

                        if (sentencia.executeUpdate() == 0) {

                            throw new SQLException(
                                "Stock insuficiente: " + videojuego.getNombre()
                            );
                        }
                    }
                }

                // 5. CONFIRMAR TODOS LOS CAMBIOS
                conexion.commit();

                return true;

            } catch (SQLException | RuntimeException e) {

                // CANCELAR TODOS LOS CAMBIOS
                conexion.rollback();

                throw e;
            }
        }
    }

    // GENERAR NUMERO DE COMPRA AUTOMATICAMENTE
    public int obtenerSiguienteNumero() throws SQLException {

        String sql = "SELECT COALESCE(MAX(numero), 0) + 1 FROM compras";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql);
                 ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("No se pudo generar el número de compra.");
    }
}
