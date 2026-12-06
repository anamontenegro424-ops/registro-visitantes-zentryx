package com.zentryx;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println("Bienvenidos al sistema Zentryx");
        try {
    ConexionBD.conectar();
    System.out.println("Conexion con MySQL exitosa");
} catch (java.sql.SQLException e) {
    System.out.println("Error de conexion: " + e.getMessage());
}
       Visitante visitante1 = new Visitante("Carlos", "Pérez", "123456789", "3001234567");
       VisitanteDAO dao = new VisitanteDAO();

boolean registrado = dao.registrarVisitante(visitante1);

System.out.println("¿Visitante registrado?: " + registrado);
dao.listarVisitantes();
boolean actualizado = dao.actualizarTelefono("123456789", "3105556677");

System.out.println("¿Teléfono actualizado?: " + actualizado);
       System.out.println(visitante1.verificarAutorizacion());
       visitante1.autorizar();
       System.out.println(visitante1.verificarAutorizacion());
       System.out.println(visitante1.mostrarDatos());

     boolean eliminado = dao.eliminarVisitante("123456789");
    System.out.println("¿Visitante eliminado?: " + eliminado);
    dao.listarVisitantes();

    }
}
