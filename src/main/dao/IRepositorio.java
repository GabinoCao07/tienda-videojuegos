package tienda.dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface IRepositorio<T> {

    // Agregar un registro
    boolean insertar(T objeto) throws SQLException;

    // Consultar todos los registros
    ArrayList<T> listar() throws SQLException;

    // Modificar un registro
    boolean actualizar(int id, T objeto) throws SQLException;

    // Eliminar un registro
    boolean eliminar(int id) throws SQLException;
}
