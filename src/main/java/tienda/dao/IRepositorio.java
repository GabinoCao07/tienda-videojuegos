package tienda.dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface IRepositorio<T> {

    // CREATE: insertar un objeto
    boolean insertar(T objeto, int idTienda) throws SQLException;

    // READ: listar los objetos de una tienda
    ArrayList<T> listar(int idTienda) throws SQLException;

    // UPDATE: actualizar un objeto
    boolean actualizar(int id, T objeto) throws SQLException;

    // DELETE: eliminar un objeto
    boolean eliminar(int id) throws SQLException;
}