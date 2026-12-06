package com.zentryx;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConexionBD {

    public static Connection conectar() throws SQLException {

        Properties propiedades = new Properties();

        try (FileInputStream archivo = new FileInputStream("config.properties")) {
            propiedades.load(archivo);
            System.out.println("Propiedades encontradas: " + propiedades.stringPropertyNames());
        } catch (IOException e) {
            throw new SQLException("No se pudo leer config.properties", e);
        }

        String url = propiedades.getProperty("db.url");
        String usuario = propiedades.getProperty("db.user");
        String clave = propiedades.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, clave);
    }
}