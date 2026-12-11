
package tienda.dao;

import tienda.Tienda;
import tienda.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TiendaDAO {

    // INSERTAR UNA NUEVA TIENDA
    public int insertar(Tienda tienda) throws SQLException {

        String sql = "INSERT INTO tiendas (nombre) VALUES (?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia =
                    conexion.prepareStatement(
                        sql,
                        PreparedStatement.RETURN_GENERATED_KEYS
                    )) {

                sentencia.setString(1, tienda.getNombre());
                sentencia.executeUpdate();

                try (ResultSet resultado = sentencia.getGeneratedKeys()) {

                    if (resultado.next()) {

                        int id = resultado.getInt(1);
                        tienda.setIdTienda(id);

                        return id;
                    }
                }
            }
        }

        throw new SQLException("No se pudo obtener el ID de la tienda.");
    }

    // LISTAR LAS TIENDAS REGISTRADAS
    public ArrayList<Tienda> listar() throws SQLException {

        ArrayList<Tienda> tiendas = new ArrayList<>();

        String sql = "SELECT id_tienda, nombre FROM tiendas ORDER BY id_tienda";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            try (PreparedStatement sentencia = conexion.prepareStatement(sql);
                 ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    Tienda tienda = new Tienda(
                        resultado.getString("nombre")
                    );

                    tienda.setIdTienda(
                        resultado.getInt("id_tienda")
                    );

                    tiendas.add(tienda);
                }
            }
        }

        return tiendas;
    }
}
