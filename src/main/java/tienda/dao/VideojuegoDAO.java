package tienda.dao;

import tienda.Videojuego;
import tienda.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VideojuegoDAO implements IRepositorio<Videojuego> {

    

    // INSERT: guardar un videojuego en la base de datos
    @Override
    public boolean insertar(Videojuego videojuego, int idTienda) throws SQLException {

        String sql = "INSERT INTO videojuegos (nombre, stock, genero, precio, id_tienda) " + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setString(1, videojuego.getNombre());
                sentencia.setInt(2, videojuego.getStock());
                sentencia.setString(3, videojuego.getGenero());
                sentencia.setDouble(4, videojuego.getPrecio());
                sentencia.setInt(5, idTienda);

                return sentencia.executeUpdate() > 0;
            }
        }
    }

    // SELECT: obtener todos los videojuegos de una tienda
    @Override
    public ArrayList<Videojuego> listar(int idTienda) throws SQLException {

        ArrayList<Videojuego> videojuegos = new ArrayList<>();

        String sql = "SELECT id_videojuego, nombre, stock, genero, precio " + "FROM videojuegos WHERE id_tienda = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setInt(1, idTienda);

                try (ResultSet resultado = sentencia.executeQuery()) {

                    while (resultado.next()) {

                        Videojuego videojuego = new Videojuego(
                            resultado.getString("nombre"),
                            resultado.getDouble("precio"),
                            resultado.getString("genero"),
                            resultado.getInt("stock")
                        );

                            videojuego.setIdVideojuego(
                            resultado.getInt("id_videojuego")
                            );

                        videojuegos.add(videojuego);
                    }
                }
            }
        }

        return videojuegos;

        
    }

    // UPDATE: actualizar el stock de un videojuego
    @Override
public boolean actualizar(int id, Videojuego videojuego) throws SQLException {

    String sql = "UPDATE videojuegos SET stock = ? WHERE id_videojuego = ?";

    try (Connection conexion = ConexionBD.conectar()) {

        if (conexion == null) {
            throw new SQLException("No se pudo establecer la conexión.");
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, videojuego.getStock());
            sentencia.setInt(2, id);

            return sentencia.executeUpdate() > 0;
        }
    }
}

    @Override
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM videojuegos WHERE id_videojuego = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setInt(1, id);

                return sentencia.executeUpdate() > 0;
            }
        }
    }
}
