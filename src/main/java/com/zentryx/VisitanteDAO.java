package com.zentryx;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class VisitanteDAO {
    public boolean registrarVisitante(Visitante visitante) {

    String sql = "INSERT INTO visitante (nombre, apellido, documento, telefono) VALUES (?, ?, ?, ?)";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {
consulta.setString(1, visitante.getNombre());
consulta.setString(2, visitante.getApellido());
consulta.setString(3, visitante.getDocumento());
consulta.setString(4, visitante.getTelefono());

int filas = consulta.executeUpdate();
        return filas > 0;

    } catch (SQLException e) {
        System.out.println("Error al registrar visitante: " + e.getMessage());
        return false;
    }
}
public void listarVisitantes() {
    String sql = "SELECT * FROM visitante";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql);
         ResultSet resultado = consulta.executeQuery()) {

        while (resultado.next()) {
            System.out.println(
                "ID: " + resultado.getInt("id_visitante")
                + " | Nombre: " + resultado.getString("nombre")
                + " | Apellido: " + resultado.getString("apellido")
                + " | Documento: " + resultado.getString("documento")
                + " | Teléfono: " + resultado.getString("telefono")
            );
        }

    } catch (SQLException e) {
        System.out.println("Error al consultar visitantes: " + e.getMessage());
    }
}
public boolean actualizarTelefono(String documento, String nuevoTelefono) {

    String sql = "UPDATE visitante SET telefono = ? WHERE documento = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setString(1, nuevoTelefono);
        consulta.setString(2, documento);

        int filas = consulta.executeUpdate();

        return filas > 0;

    } catch (SQLException e) {
        System.out.println("Error al actualizar visitante: " + e.getMessage());
        return false;
    }
}
public boolean eliminarVisitante(String documento) {

    String sql = "DELETE FROM visitante WHERE documento = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement consulta = conexion.prepareStatement(sql)) {

        consulta.setString(1, documento);

        int filas = consulta.executeUpdate();

        return filas > 0;

    } catch (SQLException e) {
        System.out.println("Error al eliminar visitante: " + e.getMessage());
        return false;
    }
}
}
